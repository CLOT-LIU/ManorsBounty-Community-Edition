package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber
public class IceBarrierHurtProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            IceBarrierHurtProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getSource(), (Entity)event.getEntity(), event.getAmount());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity, double amount) {
        IceBarrierHurtProcedure.execute(null, world, x, y, z, damagesource, entity, amount);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity, double amount) {
        LivingEntity _livEnt0;
        if (damagesource == null || entity == null) {
            return;
        }
        double amountSet = 0.0;
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ICE_BARRIER.get()) && !damagesource.is(DamageTypes.MOB_ATTACK) && !damagesource.is(DamageTypes.MOB_ATTACK_NO_AGGRO) && !damagesource.is(DamageTypes.PLAYER_ATTACK)) {
            LivingEntity _livEnt;
            amountSet = ((Biome)world.getBiome(BlockPos.containing((double)x, (double)y, (double)z)).value()).getBaseTemperature() * 100.0f < 15.0f ? Math.floor((double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ICE_BARRIER.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.ICE_BARRIER.get()).getAmplifier() : 0) + 1) * 0.5) + 14.0 : (((Biome)world.getBiome(BlockPos.containing((double)x, (double)y, (double)z)).value()).getBaseTemperature() * 100.0f > 150.0f ? Math.floor((double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ICE_BARRIER.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.ICE_BARRIER.get()).getAmplifier() : 0) + 1) * 0.5) + 2.0 : Math.floor((double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ICE_BARRIER.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.ICE_BARRIER.get()).getAmplifier() : 0) + 1) * 0.5) + 6.0);
            if (amount < amountSet) {
                if (event instanceof LivingHurtEvent) {
                    LivingHurtEvent _hurt9 = (LivingHurtEvent)event;
                    _hurt9.setAmount((float)(amount * 0.25));
                }
                if (world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.hurt_freeze")), SoundSource.PLAYERS, 1.25f, 1.0f);
                    } else {
                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.hurt_freeze")), SoundSource.PLAYERS, 1.25f, 1.0f, false);
                    }
                }
                if (entity.getTicksFrozen() < 40) {
                    entity.setTicksFrozen(40);
                }
            } else {
                if (event instanceof LivingHurtEvent) {
                    LivingHurtEvent _hurt13 = (LivingHurtEvent)event;
                    _hurt13.setAmount((float)(amount * 0.25));
                }
                if (world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.glass.break")), SoundSource.PLAYERS, 0.8f, 1.2f);
                    } else {
                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.glass.break")), SoundSource.PLAYERS, 0.8f, 1.2f, false);
                    }
                }
                if (entity.getTicksFrozen() < 40) {
                    entity.setTicksFrozen(40);
                }
                world.levelEvent(2001, BlockPos.containing((double)x, (double)(y + (double)(entity.getBbHeight() / 2.0f)), (double)z), Block.getId((BlockState)Blocks.ICE.defaultBlockState()));
                if (entity instanceof LivingEntity) {
                    LivingEntity _entity = (LivingEntity)entity;
                    _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.ICE_BARRIER.get());
                }
            }
        }
    }
}

