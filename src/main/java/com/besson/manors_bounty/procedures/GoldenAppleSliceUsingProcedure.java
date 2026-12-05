package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import com.besson.manors_bounty.init.ItemsFood;

public class GoldenAppleSliceUsingProcedure {
    public static void execute(Entity entity, ItemStack itemstack) {
        LivingEntity _entity;
        if (entity == null) {
            return;
        }
        if (itemstack.getItem() == ItemsFood.GOLDEN_APPLE_SLICE.get()) {
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 800, 0, false, true));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 40, 1, false, true));
            }
        }
        if (itemstack.getItem() == ItemsFood.ENCHANTED_GOLDEN_APPLE_SLICE.get()) {
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 800, 3, false, true));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 140, 1, false, true));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                _entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 2000, 0, false, true));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 2000, 0, false, true));
            }
        }
    }
}

