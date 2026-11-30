package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.procedures.DoFruitEffectEnableCheckProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;

public class LemonadeUsingProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (DoFruitEffectEnableCheckProcedure.execute(world)) {
            LivingEntity _entity;
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.ROSA_HEDGE.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.RUTIN_LEMONENE.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.BURSTING_BERRY.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.CHERRY_BLOSSOMS_WEEPING.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.MELON_GRAVITY.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.MOMENTARY_METEOR.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION_METAMORPHOSIS.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.SEA_TOUCH.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.SUMMER_HEATWAVE.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.GEM_EXCAVATION.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.HAPPY_AURA.get());
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.removeEffect((MobEffect)ManorsBountyModMobEffects.DARK_WRATH.get());
            }
            if (world instanceof Level) {
                Level _level = (Level)world;
                if (!_level.isClientSide()) {
                    _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.brewing_stand.brew")), SoundSource.PLAYERS, 1.0f, 1.0f);
                } else {
                    _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.brewing_stand.brew")), SoundSource.PLAYERS, 1.0f, 1.0f, false);
                }
            }
        }
    }
}

