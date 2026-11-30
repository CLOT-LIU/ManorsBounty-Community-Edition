package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class FruitEffectTimeAddProcedure {
    public static void execute(Entity entity, double addValue) {
        if (entity == null) {
            return;
        }
        if (entity == null || entity.level().isClientSide()) {
            return;
        }
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        LivingEntity livingEntity = (LivingEntity)entity;
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.BURSTING_BERRY.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.CHERRY_BLOSSOMS_WEEPING.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.MELON_GRAVITY.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.MOMENTARY_METEOR.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.ROSA_HEDGE.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.RUTIN_LEMONENE.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.SEA_TOUCH.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.SUMMER_HEATWAVE.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.DARK_WRATH.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.GEM_EXCAVATION.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get(), addValue);
        FruitEffectTimeAddProcedure.addEffectDurationIfPresent(livingEntity, (MobEffect)ManorsBountyModMobEffects.HAPPY_AURA.get(), addValue);
    }

    private static void addEffectDurationIfPresent(LivingEntity livingEntity, MobEffect mobEffect, double addValue) {
        if (livingEntity.hasEffect(mobEffect)) {
            MobEffectInstance existingEffect = livingEntity.getEffect(mobEffect);
            int newDuration = (int)((double)existingEffect.getDuration() * addValue);
            int amplifier = existingEffect.getAmplifier();
            livingEntity.addEffect(new MobEffectInstance(mobEffect, newDuration, amplifier, false, false));
        }
    }
}

