package com.besson.manors_bounty;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import com.besson.manors_bounty.init.ManorsBountyModBlockEntities;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModEntities;
import com.besson.manors_bounty.init.ManorsBountyModFluidTypes;
import com.besson.manors_bounty.init.ManorsBountyModFluids;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import com.besson.manors_bounty.init.ManorsBountyModMenus;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.init.ManorsBountyModSounds;
import com.besson.manors_bounty.init.ManorsBountyModTabs;
import com.besson.manors_bounty.world.features.StructureFeature;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.util.thread.SidedThreadGroups;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.registries.ForgeRegistries;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(value="manors_bounty")
public class ManorsBountyMod {
    public static final Logger LOGGER = LogManager.getLogger(ManorsBountyMod.class);
    public static final String MODID = "manors_bounty";
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel PACKET_HANDLER = NetworkRegistry.newSimpleChannel((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "manors_bounty"), () -> "1", "1"::equals, "1"::equals);
    private static int messageID = 0;
    private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<AbstractMap.SimpleEntry<Runnable, Integer>>();

    public ManorsBountyMod(FMLJavaModLoadingContext context) {
        MinecraftForge.EVENT_BUS.register(this);
        IEventBus bus = context.getModEventBus();
        ManorsBountyModSounds.REGISTRY.register(bus);
        ManorsBountyModBlocks.REGISTRY.register(bus);
        ManorsBountyModBlockEntities.REGISTRY.register(bus);
        ManorsBountyModItems.REGISTRY.register(bus);
        ManorsBountyModEntities.REGISTRY.register(bus);
        ManorsBountyModTabs.REGISTRY.register(bus);
        StructureFeature.REGISTRY.register(bus);
        ManorsBountyModMobEffects.REGISTRY.register(bus);
        ManorsBountyModMenus.REGISTRY.register(bus);
        ManorsBountyModFluids.REGISTRY.register(bus);
        ManorsBountyModFluidTypes.REGISTRY.register(bus);
    }

    public static <T> void addNetworkMessage(Class<T> messageType, BiConsumer<T, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, T> decoder, BiConsumer<T, Supplier<NetworkEvent.Context>> messageConsumer) {
        PACKET_HANDLER.registerMessage(messageID, messageType, encoder, decoder, messageConsumer);
        ++messageID;
    }

    public static void queueServerWork(int tick, Runnable action) {
        if (Thread.currentThread().getThreadGroup() == SidedThreadGroups.SERVER) {
            workQueue.add(new AbstractMap.SimpleEntry<Runnable, Integer>(action, tick));
        }
    }

    @SubscribeEvent
    public void tick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            ArrayList<Map.Entry<Runnable, Integer>> actions = new ArrayList<>();
            workQueue.forEach(work -> {
                work.setValue((Integer)work.getValue() - 1);
                if ((Integer)work.getValue() == 0) {
                    actions.add(work);
                }
            });
            actions.forEach(e -> ((Runnable)e.getKey()).run());
            workQueue.removeAll(actions);
        }
    }

    public static class CuriosApiHelper {
        public static IItemHandler getCuriosInventory(Player player) {
            return null;
        }

        public static boolean isCurioItem(ItemStack itemstack) {
            return ForgeRegistries.ITEMS.tags().getTagNames().filter(tagKey -> tagKey.location().getNamespace().equals("curios")).anyMatch(tagKey -> ForgeRegistries.ITEMS.tags().getTag(tagKey).contains(itemstack.getItem()));
        }
    }
}

