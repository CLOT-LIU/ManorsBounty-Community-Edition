package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.util.NonNullSupplier;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class BurstingBerryAttackProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            BurstingBerryAttackProcedure.execute((Event)event, event.getSource().getEntity(), event.getAmount());
        }
    }

    public static void execute(Entity sourceentity, double amount) {
        BurstingBerryAttackProcedure.execute(null, sourceentity, amount);
    }

    private static void execute(@Nullable Event event, Entity sourceentity, double amount) {
        LivingEntity _livEnt3;
        Player player;
        LivingEntity _livEnt0;
        if (sourceentity == null) {
            return;
        }
        if (sourceentity instanceof LivingEntity && (_livEnt0 = (LivingEntity)sourceentity).hasEffect((MobEffect)ManorsBountyModMobEffects.BURSTING_BERRY.get()) && sourceentity instanceof Player && (player = (Player)sourceentity).getAttackStrengthScale(0.5f) >= 0.9f && sourceentity.fallDistance > 0.0f && !sourceentity.isSprinting() && !sourceentity.isPassenger() && (!(sourceentity instanceof LivingEntity) || !(_livEnt3 = (LivingEntity)sourceentity).hasEffect(MobEffects.BLINDNESS)) && !sourceentity.isInWaterOrBubble() && !sourceentity.onGround() && event instanceof LivingHurtEvent) {
            LivingHurtEvent _hurt6 = (LivingHurtEvent)event;
            _hurt6.setAmount((float)(amount * ((ManorsBountyModVariables.PlayerVariables)sourceentity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).AdditionalDamageMultiplier));
        }
    }
}

