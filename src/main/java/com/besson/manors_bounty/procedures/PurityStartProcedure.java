package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class PurityStartProcedure {
    public static void execute(Entity entity) {
        float f;
        float f2;
        if (entity == null) {
            return;
        }
        double heal_amount = 0.0;
        if (entity instanceof LivingEntity) {
            LivingEntity _entity = (LivingEntity)entity;
            _entity.getActiveEffects().stream().filter(effect -> effect.getEffect().getCategory() == MobEffectCategory.HARMFUL).forEach(effect -> _entity.removeEffect(effect.getEffect()));
        }
        if (entity instanceof LivingEntity) {
            LivingEntity _livEnt = (LivingEntity)entity;
            f2 = _livEnt.getMaxHealth();
        } else {
            f2 = -1.0f;
        }
        if (entity instanceof LivingEntity) {
            LivingEntity _livEnt = (LivingEntity)entity;
            f = _livEnt.getHealth();
        } else {
            f = -1.0f;
        }
        if (f2 - f > 0.0f) {
            LivingEntity _livEnt;
            float f3;
            float f4;
            if (entity instanceof LivingEntity) {
                LivingEntity _livEnt2 = (LivingEntity)entity;
                f4 = _livEnt2.getMaxHealth();
            } else {
                f4 = -1.0f;
            }
            if (entity instanceof LivingEntity) {
                LivingEntity _livEnt3 = (LivingEntity)entity;
                f3 = _livEnt3.getHealth();
            } else {
                f3 = -1.0f;
            }
            heal_amount = Math.floor((double)(f4 - f3) * ((double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.PURITY.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.PURITY.get()).getAmplifier() : 0) + 1) * 0.025 + 0.3));
            if (entity instanceof LivingEntity) {
                ((LivingEntity)entity).heal((float)heal_amount);
            }
        }
    }
}

