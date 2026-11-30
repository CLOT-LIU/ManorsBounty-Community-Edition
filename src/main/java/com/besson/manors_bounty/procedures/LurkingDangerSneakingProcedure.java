package com.besson.manors_bounty.procedures;

import java.util.UUID;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.common.util.NonNullSupplier;

public class LurkingDangerSneakingProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        double time = 0.0;
        if (entity.isShiftKeyDown()) {
            LivingEntity _livEnt;
            time = 30 - (entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get()).getAmplifier() : 0) * 2;
            if (((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).LurkingDangerSneakingTick >= time) {
                LivingEntity _entity;
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 2, 0, false, false));
                }
                if (!((LivingEntity)entity).getAttribute(Attributes.MOVEMENT_SPEED).hasModifier(new AttributeModifier(UUID.nameUUIDFromBytes("manors_bounty:50e887ba-84fb-438f-a3fc-fc27ed3a7607".getBytes()), "50e887ba-84fb-438f-a3fc-fc27ed3a7607", 0.8 + (double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get()).getAmplifier() : 0) + 1) * 0.06, AttributeModifier.Operation.MULTIPLY_TOTAL))) {
                    LivingEntity _livEnt2;
                    ((LivingEntity)entity).getAttribute(Attributes.MOVEMENT_SPEED).addTransientModifier(new AttributeModifier(UUID.nameUUIDFromBytes("manors_bounty:50e887ba-84fb-438f-a3fc-fc27ed3a7607".getBytes()), "50e887ba-84fb-438f-a3fc-fc27ed3a7607", 0.8 + (double)((entity instanceof LivingEntity && (_livEnt2 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get()) ? _livEnt2.getEffect((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get()).getAmplifier() : 0) + 1) * 0.06, AttributeModifier.Operation.MULTIPLY_TOTAL));
                }
            } else {
                entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
                    capability.LurkingDangerSneakingTick = ((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).LurkingDangerSneakingTick + 1.0;
                    capability.markSyncDirty();
                });
            }
        } else {
            if (((LivingEntity)entity).getAttribute(Attributes.MOVEMENT_SPEED).getModifier(UUID.fromString("50e887ba-84fb-438f-a3fc-fc27ed3a7607")) != null) {
                LivingEntity _entity;
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 20, 4, false, true));
                }
                entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
                    capability.LurkingDangerSneakingTick = 0.0;
                    capability.markSyncDirty();
                });
            } else if (((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).LurkingDangerSneakingTick >= 0.0) {
                entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
                    capability.LurkingDangerSneakingTick = 0.0;
                    capability.markSyncDirty();
                });
            }
            ((LivingEntity)entity).getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(UUID.fromString("50e887ba-84fb-438f-a3fc-fc27ed3a7607"));
        }
    }
}

