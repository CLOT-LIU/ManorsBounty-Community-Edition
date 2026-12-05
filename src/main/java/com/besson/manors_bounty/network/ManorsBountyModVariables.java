package com.besson.manors_bounty.network;

import java.util.function.Supplier;
import com.besson.manors_bounty.ManorsBountyMod;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class ManorsBountyModVariables {
    public static final Capability<PlayerVariables> PLAYER_VARIABLES = CapabilityManager.get((CapabilityToken)new CapabilityToken<PlayerVariables>(){});

    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        ManorsBountyMod.addNetworkMessage(3, SavedDataSyncMessage.class, SavedDataSyncMessage::buffer, SavedDataSyncMessage::new, SavedDataSyncMessage::handleData);
        ManorsBountyMod.addNetworkMessage(4, PlayerVariablesSyncMessage.class, PlayerVariablesSyncMessage::buffer, PlayerVariablesSyncMessage::new, PlayerVariablesSyncMessage::handleData);
    }

    @SubscribeEvent
    public static void init(RegisterCapabilitiesEvent event) {
        event.register(PlayerVariables.class);
    }

    public static class SavedDataSyncMessage {
        private final int dataType;
        private final SavedData data;

        public SavedDataSyncMessage(int dataType, SavedData data) {
            this.dataType = dataType;
            this.data = data;
        }

        public SavedDataSyncMessage(FriendlyByteBuf buffer) {
            int dataType = buffer.readInt();
            CompoundTag nbt = buffer.readNbt();
            SavedData data = null;
            if (nbt != null) {
                SavedData savedData = data = dataType == 0 ? new MapVariables() : new WorldVariables();
                if (data instanceof MapVariables) {
                    MapVariables mapVariables = (MapVariables)data;
                    mapVariables.read(nbt);
                } else if (data instanceof WorldVariables) {
                    WorldVariables worldVariables = (WorldVariables)data;
                    worldVariables.read(nbt);
                }
            }
            this.dataType = dataType;
            this.data = data;
        }

        public static void buffer(SavedDataSyncMessage message, FriendlyByteBuf buffer) {
            buffer.writeInt(message.dataType);
            if (message.data != null) {
                buffer.writeNbt(message.data.save(new CompoundTag()));
            }
        }

        public static void handleData(SavedDataSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
            NetworkEvent.Context context = contextSupplier.get();
            context.enqueueWork(() -> {
                if (!context.getDirection().getReceptionSide().isServer() && message.data != null) {
                    if (message.dataType == 0) {
                        MapVariables.clientSide.read(message.data.save(new CompoundTag()));
                    } else {
                        WorldVariables.clientSide.read(message.data.save(new CompoundTag()));
                    }
                }
            });
            context.setPacketHandled(true);
        }
    }

    public record PlayerVariablesSyncMessage(PlayerVariables data) {
        public PlayerVariablesSyncMessage(FriendlyByteBuf buffer) {
            this(new PlayerVariables());
            this.data.deserializeNBT(buffer.readNbt());
        }

        public static void buffer(PlayerVariablesSyncMessage message, FriendlyByteBuf buffer) {
            buffer.writeNbt(message.data().serializeNBT());
        }

        public static void handleData(PlayerVariablesSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
            NetworkEvent.Context context = contextSupplier.get();
            context.enqueueWork(() -> {
                if (!context.getDirection().getReceptionSide().isServer() && message.data != null) {
                    Minecraft.getInstance().player.getCapability(PLAYER_VARIABLES).ifPresent(cap -> cap.deserializeNBT(message.data.serializeNBT()));
                }
            });
            context.setPacketHandled(true);
        }
    }

    public static class PlayerVariables
    implements INBTSerializable<CompoundTag> {
        boolean _syncDirty = false;
        public double AdditionalDamageMultiplier = 1.0;
        public double LurkingDangerSneakingTick = 0.0;
        public double PoisonHealTick = 0.0;
        public double b_type_foods_effect_time_client = 0.0;
        public double c_type_foods_effect_time_client = 0.0;
        public boolean do_fruit_effect_enable_client = false;
        public boolean eat_tomato = false;
        public double rare_b_type_foods_effect_time_client = 0.0;
        public double rare_c_type_foods_effect_time_client = 0.0;

        public CompoundTag serializeNBT() {
            CompoundTag nbt = new CompoundTag();
            nbt.putDouble("AdditionalDamageMultiplier", this.AdditionalDamageMultiplier);
            nbt.putDouble("LurkingDangerSneakingTick", this.LurkingDangerSneakingTick);
            nbt.putDouble("PoisonHealTick", this.PoisonHealTick);
            nbt.putDouble("b_type_foods_effect_time_client", this.b_type_foods_effect_time_client);
            nbt.putDouble("c_type_foods_effect_time_client", this.c_type_foods_effect_time_client);
            nbt.putBoolean("do_fruit_effect_enable_client", this.do_fruit_effect_enable_client);
            nbt.putBoolean("eat_tomato", this.eat_tomato);
            nbt.putDouble("rare_b_type_foods_effect_time_client", this.rare_b_type_foods_effect_time_client);
            nbt.putDouble("rare_c_type_foods_effect_time_client", this.rare_c_type_foods_effect_time_client);
            return nbt;
        }

        public void deserializeNBT(CompoundTag nbt) {
            this.AdditionalDamageMultiplier = nbt.getDouble("AdditionalDamageMultiplier");
            this.LurkingDangerSneakingTick = nbt.getDouble("LurkingDangerSneakingTick");
            this.PoisonHealTick = nbt.getDouble("PoisonHealTick");
            this.b_type_foods_effect_time_client = nbt.getDouble("b_type_foods_effect_time_client");
            this.c_type_foods_effect_time_client = nbt.getDouble("c_type_foods_effect_time_client");
            this.do_fruit_effect_enable_client = nbt.getBoolean("do_fruit_effect_enable_client");
            this.eat_tomato = nbt.getBoolean("eat_tomato");
            this.rare_b_type_foods_effect_time_client = nbt.getDouble("rare_b_type_foods_effect_time_client");
            this.rare_c_type_foods_effect_time_client = nbt.getDouble("rare_c_type_foods_effect_time_client");
        }

        public void markSyncDirty() {
            this._syncDirty = true;
        }
    }

    @Mod.EventBusSubscriber
    private static class PlayerVariablesProvider
    implements ICapabilitySerializable<CompoundTag> {
        private final PlayerVariables playerVariables = new PlayerVariables();
        private final LazyOptional<PlayerVariables> instance = LazyOptional.of(() -> this.playerVariables);

        private PlayerVariablesProvider() {
        }

        @SubscribeEvent
        public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
            if (event.getObject() instanceof Player && !(event.getObject() instanceof FakePlayer)) {
                event.addCapability(ResourceLocation.fromNamespaceAndPath("manors_bounty", "player_variables"), (ICapabilityProvider)new PlayerVariablesProvider());
            }
        }

        public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
            return cap == PLAYER_VARIABLES ? this.instance.cast() : LazyOptional.empty();
        }

        public CompoundTag serializeNBT() {
            return this.playerVariables.serializeNBT();
        }

        public void deserializeNBT(CompoundTag nbt) {
            this.playerVariables.deserializeNBT(nbt);
        }
    }

    public static class MapVariables
    extends SavedData {
        public static final String DATA_NAME = "manors_bounty_mapvars";
        boolean _syncDirty = false;
        public boolean do_fruit_effect_enable = true;
        public double b_type_foods_effect_time = 0.0;
        public double c_type_foods_effect_time = 0.0;
        public double rutin_lemonene_max_level = 0.0;
        public double momentary_meteor_max_amount = 0.0;
        public double original_evolution_amount = 0.0;
        public double original_evolution_metamorphosis_amount = 0.0;
        public double fruit_tree_drop = 0.0;
        public double fruit_tree_blossom = 0.0;
        public double fruit_tree_fruit = 0.0;
        public double fruit_tree_leaves_fruit_chance = 0.0;
        public double rare_variant_chance = 0.0;
        public double black_dirt_grow_truffle_chance = 0.0;
        public double rare_b_type_foods_effect_time = 0.0;
        public double rare_c_type_foods_effect_time = 0.0;
        static MapVariables clientSide = new MapVariables();

        public static MapVariables load(CompoundTag tag) {
            MapVariables data = new MapVariables();
            data.read(tag);
            return data;
        }

        public void read(CompoundTag nbt) {
            this.do_fruit_effect_enable = nbt.getBoolean("do_fruit_effect_enable");
            this.b_type_foods_effect_time = nbt.getDouble("b_type_foods_effect_time");
            this.c_type_foods_effect_time = nbt.getDouble("c_type_foods_effect_time");
            this.rutin_lemonene_max_level = nbt.getDouble("rutin_lemonene_max_level");
            this.momentary_meteor_max_amount = nbt.getDouble("momentary_meteor_max_amount");
            this.original_evolution_amount = nbt.getDouble("original_evolution_amount");
            this.original_evolution_metamorphosis_amount = nbt.getDouble("original_evolution_metamorphosis_amount");
            this.fruit_tree_drop = nbt.getDouble("fruit_tree_drop");
            this.fruit_tree_blossom = nbt.getDouble("fruit_tree_blossom");
            this.fruit_tree_fruit = nbt.getDouble("fruit_tree_fruit");
            this.fruit_tree_leaves_fruit_chance = nbt.getDouble("fruit_tree_leaves_fruit_chance");
            this.rare_variant_chance = nbt.getDouble("rare_variant_chance");
            this.black_dirt_grow_truffle_chance = nbt.getDouble("black_dirt_grow_truffle_chance");
            this.rare_b_type_foods_effect_time = nbt.getDouble("rare_b_type_foods_effect_time");
            this.rare_c_type_foods_effect_time = nbt.getDouble("rare_c_type_foods_effect_time");
        }

        public CompoundTag save(CompoundTag nbt) {
            nbt.putBoolean("do_fruit_effect_enable", this.do_fruit_effect_enable);
            nbt.putDouble("b_type_foods_effect_time", this.b_type_foods_effect_time);
            nbt.putDouble("c_type_foods_effect_time", this.c_type_foods_effect_time);
            nbt.putDouble("rutin_lemonene_max_level", this.rutin_lemonene_max_level);
            nbt.putDouble("momentary_meteor_max_amount", this.momentary_meteor_max_amount);
            nbt.putDouble("original_evolution_amount", this.original_evolution_amount);
            nbt.putDouble("original_evolution_metamorphosis_amount", this.original_evolution_metamorphosis_amount);
            nbt.putDouble("fruit_tree_drop", this.fruit_tree_drop);
            nbt.putDouble("fruit_tree_blossom", this.fruit_tree_blossom);
            nbt.putDouble("fruit_tree_fruit", this.fruit_tree_fruit);
            nbt.putDouble("fruit_tree_leaves_fruit_chance", this.fruit_tree_leaves_fruit_chance);
            nbt.putDouble("rare_variant_chance", this.rare_variant_chance);
            nbt.putDouble("black_dirt_grow_truffle_chance", this.black_dirt_grow_truffle_chance);
            nbt.putDouble("rare_b_type_foods_effect_time", this.rare_b_type_foods_effect_time);
            nbt.putDouble("rare_c_type_foods_effect_time", this.rare_c_type_foods_effect_time);
            return nbt;
        }

        public void markSyncDirty() {
            this.setDirty();
            this._syncDirty = true;
        }

        public static MapVariables get(LevelAccessor world) {
            if (world instanceof ServerLevelAccessor) {
                ServerLevelAccessor serverLevelAcc = (ServerLevelAccessor)world;
                return (MapVariables)serverLevelAcc.getLevel().getServer().getLevel(Level.OVERWORLD).getDataStorage().computeIfAbsent(e -> MapVariables.load(e), MapVariables::new, DATA_NAME);
            }
            return clientSide;
        }
    }

    public static class WorldVariables
    extends SavedData {
        public static final String DATA_NAME = "manors_bounty_worldvars";
        boolean _syncDirty = false;
        static WorldVariables clientSide = new WorldVariables();

        public static WorldVariables load(CompoundTag tag) {
            WorldVariables data = new WorldVariables();
            data.read(tag);
            return data;
        }

        public void read(CompoundTag nbt) {
        }

        public CompoundTag save(CompoundTag nbt) {
            return nbt;
        }

        public void markSyncDirty() {
            this.setDirty();
            this._syncDirty = true;
        }

        public static WorldVariables get(LevelAccessor world) {
            if (world instanceof ServerLevel) {
                ServerLevel level = (ServerLevel)world;
                return (WorldVariables)level.getDataStorage().computeIfAbsent(e -> WorldVariables.load(e), WorldVariables::new, DATA_NAME);
            }
            return clientSide;
        }
    }

    @Mod.EventBusSubscriber
    public static class EventBusVariableHandlers {
        @SubscribeEvent
        public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
            Player player = event.getEntity();
            if (player instanceof ServerPlayer) {
                ServerPlayer player2 = (ServerPlayer)player;
                player2.getCapability(PLAYER_VARIABLES).ifPresent(capability -> ManorsBountyMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player2), new PlayerVariablesSyncMessage((PlayerVariables)capability)));
            }
        }

        @SubscribeEvent
        public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
            Player player = event.getEntity();
            if (player instanceof ServerPlayer) {
                ServerPlayer player2 = (ServerPlayer)player;
                player2.getCapability(PLAYER_VARIABLES).ifPresent(capability -> ManorsBountyMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player2), new PlayerVariablesSyncMessage((PlayerVariables)capability)));
            }
        }

        @SubscribeEvent
        public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
            Player player = event.getEntity();
            if (player instanceof ServerPlayer) {
                ServerPlayer player2 = (ServerPlayer)player;
                player2.getCapability(PLAYER_VARIABLES).ifPresent(capability -> ManorsBountyMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player2), new PlayerVariablesSyncMessage((PlayerVariables)capability)));
            }
        }

        @SubscribeEvent
        public static void onPlayerTickUpdateSyncPlayerVariables(TickEvent.PlayerTickEvent event) {
            Player player;
            if (event.phase == TickEvent.Phase.END && (player = event.player) instanceof ServerPlayer) {
                ServerPlayer player2 = (ServerPlayer)player;
                player2.getCapability(PLAYER_VARIABLES).ifPresent(capability -> {
                    if (capability._syncDirty) {
                        ManorsBountyMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player2), new PlayerVariablesSyncMessage((PlayerVariables)capability));
                        capability._syncDirty = false;
                    }
                });
            }
        }

        @SubscribeEvent
        public static void clonePlayer(PlayerEvent.Clone event) {
            event.getOriginal().revive();
            event.getOriginal().getCapability(PLAYER_VARIABLES).ifPresent(original -> event.getEntity().getCapability(PLAYER_VARIABLES).ifPresent(clone -> {
                clone.b_type_foods_effect_time_client = original.b_type_foods_effect_time_client;
                clone.c_type_foods_effect_time_client = original.c_type_foods_effect_time_client;
                clone.do_fruit_effect_enable_client = original.do_fruit_effect_enable_client;
                clone.eat_tomato = original.eat_tomato;
                clone.rare_b_type_foods_effect_time_client = original.rare_b_type_foods_effect_time_client;
                clone.rare_c_type_foods_effect_time_client = original.rare_c_type_foods_effect_time_client;
                if (!event.isWasDeath()) {
                    clone.AdditionalDamageMultiplier = original.AdditionalDamageMultiplier;
                    clone.LurkingDangerSneakingTick = original.LurkingDangerSneakingTick;
                    clone.PoisonHealTick = original.PoisonHealTick;
                }
            }));
        }

        @SubscribeEvent
        public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
            Player player = event.getEntity();
            if (player instanceof ServerPlayer) {
                ServerPlayer player2 = (ServerPlayer)player;
                MapVariables mapdata = MapVariables.get((LevelAccessor)player2.level());
                WorldVariables worlddata = WorldVariables.get((LevelAccessor)player2.level());
                if (mapdata != null) {
                    ManorsBountyMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player2), new SavedDataSyncMessage(0, mapdata));
                }
                if (worlddata != null) {
                    ManorsBountyMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player2), new SavedDataSyncMessage(1, worlddata));
                }
            }
        }

        @SubscribeEvent
        public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
            ServerPlayer player;
            WorldVariables worlddata;
            Player player2 = event.getEntity();
            if (player2 instanceof ServerPlayer && (worlddata = WorldVariables.get((LevelAccessor)(player = (ServerPlayer)player2).level())) != null) {
                ManorsBountyMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player), new SavedDataSyncMessage(1, worlddata));
            }
        }

        @SubscribeEvent
        public static void onWorldTick(TickEvent.LevelTickEvent event) {
            Level level;
            if (event.phase == TickEvent.Phase.END && (level = event.level) instanceof ServerLevel) {
                ServerLevel level2 = (ServerLevel)level;
                WorldVariables worldVariables = WorldVariables.get((LevelAccessor)level2);
                if (worldVariables._syncDirty) {
                    ManorsBountyMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(() -> ((ServerLevel)level2).dimension()), new SavedDataSyncMessage(1, worldVariables));
                    worldVariables._syncDirty = false;
                }
                MapVariables mapVariables = MapVariables.get((LevelAccessor)level2);
                if (mapVariables._syncDirty) {
                    ManorsBountyMod.PACKET_HANDLER.send(PacketDistributor.ALL.noArg(), new SavedDataSyncMessage(0, mapVariables));
                    mapVariables._syncDirty = false;
                }
            }
        }
    }
}

