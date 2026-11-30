package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.util.NonNullSupplier;

public class BurstingBerryStartProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
            LivingEntity _livEnt;
            capability.AdditionalDamageMultiplier = ((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).AdditionalDamageMultiplier + 0.15 * (double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.BURSTING_BERRY.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.BURSTING_BERRY.get()).getAmplifier() : 0) + 1);
            capability.markSyncDirty();
        });
    }
}

