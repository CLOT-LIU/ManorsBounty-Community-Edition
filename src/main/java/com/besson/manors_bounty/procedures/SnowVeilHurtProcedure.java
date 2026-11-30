package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber
public class SnowVeilHurtProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            SnowVeilHurtProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getSource(), (Entity)event.getEntity(), event.getSource().getEntity(), event.getAmount());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity, Entity sourceentity, double amount) {
        SnowVeilHurtProcedure.execute(null, world, x, y, z, damagesource, entity, sourceentity, amount);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity, Entity sourceentity, double amount) {
        LivingEntity _livEnt0;
        if (damagesource == null || entity == null) {
            return;
        }
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get())) {
            if (damagesource.is(TagKey.create((ResourceKey)Registries.DAMAGE_TYPE, (ResourceLocation)ResourceLocation.parse("minecraft:is_fire")))) {
                if (event instanceof LivingHurtEvent) {
                    LivingEntity _livEnt;
                    LivingHurtEvent _hurt = (LivingHurtEvent)event;
                    _hurt.setAmount((float)(amount * (double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get()).getAmplifier() : 0) + 1)));
                }
                if (!world.isClientSide() && world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.powder_snow.break")), SoundSource.PLAYERS, 2.0f, 1.0f);
                    } else {
                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.powder_snow.break")), SoundSource.PLAYERS, 2.0f, 1.0f, false);
                    }
                }
                if (entity instanceof LivingEntity) {
                    LivingEntity _entity = (LivingEntity)entity;
                    _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get());
                }
            } else if (sourceentity instanceof LivingEntity) {
                if (((Biome)world.getBiome(BlockPos.containing((double)x, (double)y, (double)z)).value()).getBaseTemperature() * 100.0f < 15.0f) {
                    LivingEntity _livEnt;
                    double d = Math.random();
                    int n = entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get()).getAmplifier() : 0;
                    if (d < (double)(n + 1) * 0.05 + 0.15) {
                        Entity _ent;
                        if (!world.isClientSide() && world instanceof Level) {
                            Level _level = (Level)world;
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.powder_snow.hit")), SoundSource.PLAYERS, 2.0f, 1.0f);
                            } else {
                                _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.powder_snow.hit")), SoundSource.PLAYERS, 2.0f, 1.0f, false);
                            }
                        }
                        if (event instanceof LivingHurtEvent) {
                            LivingHurtEvent _hurt = (LivingHurtEvent)event;
                            _hurt.setAmount(0.0f);
                        }
                        if (!(_ent = entity).level().isClientSide() && _ent.getServer() != null) {
                            _ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel)_ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "particle minecraft:snowflake ~ ~" + entity.getBbHeight() / 2.0f + " ~ 0 0 0 0.5 150");
                        }
                    } else {
                        if (event instanceof LivingHurtEvent) {
                            LivingEntity _livEnt2;
                            LivingHurtEvent _hurt = (LivingHurtEvent)event;
                            _hurt.setAmount((float)(amount * (1.0 - ((double)((entity instanceof LivingEntity && (_livEnt2 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get()) ? _livEnt2.getEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get()).getAmplifier() : 0) + 1) * 0.05 + 0.15))));
                        }
                        if (entity.getTicksFrozen() < 80) {
                            entity.setTicksFrozen(80);
                        }
                    }
                } else if (((Biome)world.getBiome(BlockPos.containing((double)x, (double)y, (double)z)).value()).getBaseTemperature() * 100.0f > 150.0f) {
                    if (event instanceof LivingHurtEvent) {
                        LivingEntity _livEnt;
                        LivingHurtEvent _hurt = (LivingHurtEvent)event;
                        _hurt.setAmount((float)(amount * (1.0 - ((double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get()).getAmplifier() : 0) + 1) * 0.05 + 0.05))));
                    }
                    if (entity.getTicksFrozen() < 80) {
                        entity.setTicksFrozen(80);
                    }
                } else {
                    if (event instanceof LivingHurtEvent) {
                        LivingEntity _livEnt;
                        LivingHurtEvent _hurt = (LivingHurtEvent)event;
                        _hurt.setAmount((float)(amount * (1.0 - ((double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get()).getAmplifier() : 0) + 1) * 0.05 + 0.15))));
                    }
                    if (entity.getTicksFrozen() < 80) {
                        entity.setTicksFrozen(80);
                    }
                }
            }
        }
    }
}

