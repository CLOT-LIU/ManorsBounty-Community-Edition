package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.util.NonNullSupplier;

public class PoisonHealMedicineInPoisonProcedure {
    public static void execute(Entity entity) {
        LivingEntity _livEnt0;
        if (entity == null) {
            return;
        }
        double heal_amount = 0.0;
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).hasEffect(MobEffects.POISON)) {
            if (((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).PoisonHealTick >= 19.0) {
                LivingEntity _livEnt;
                LivingEntity _livEnt2;
                entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
                    capability.PoisonHealTick = 0.0;
                    capability.markSyncDirty();
                });
                heal_amount = ((double)((entity instanceof LivingEntity && (_livEnt2 = (LivingEntity)entity).hasEffect(MobEffects.POISON) ? _livEnt2.getEffect(MobEffects.POISON).getAmplifier() : 0) + 1) * 0.1 + (double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get()).getAmplifier() : 0) + 1) * 0.025) * 20.0;
                if (entity instanceof LivingEntity) {
                    ((LivingEntity)entity).heal((float)heal_amount);
                }
            } else {
                entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
                    capability.PoisonHealTick = ((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).PoisonHealTick + 1.0;
                    capability.markSyncDirty();
                });
            }
        } else if (((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).PoisonHealTick >= 19.0) {
            LivingEntity _livEnt;
            entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
                capability.PoisonHealTick = 0.0;
                capability.markSyncDirty();
            });
            heal_amount = (double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get()).getAmplifier() : 0) + 1) * 0.025 * 5.0;
            if (entity instanceof LivingEntity) {
                ((LivingEntity)entity).heal((float)heal_amount);
            }
        } else {
            entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
                capability.PoisonHealTick = ((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).PoisonHealTick + 1.0;
                capability.markSyncDirty();
            });
        }
    }
}

