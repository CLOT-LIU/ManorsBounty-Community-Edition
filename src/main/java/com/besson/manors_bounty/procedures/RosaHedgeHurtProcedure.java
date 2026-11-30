package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class RosaHedgeHurtProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingAttackEvent event) {
        if (event != null && event.getEntity() != null) {
            RosaHedgeHurtProcedure.execute((Event)event, (Entity)event.getEntity(), event.getAmount());
        }
    }

    public static void execute(Entity entity, double amount) {
        RosaHedgeHurtProcedure.execute(null, entity, amount);
    }

    private static void execute(@Nullable Event event, Entity entity, double amount) {
        LivingEntity _livEnt0;
        if (entity == null) {
            return;
        }
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ROSA_HEDGE.get())) {
            LivingEntity _livEnt;
            int n = entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ROSA_HEDGE.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.ROSA_HEDGE.get()).getAmplifier() : 0;
            if (amount <= 0.8 * (double)(n + 1)) {
                if (event != null && event.isCancelable()) {
                    event.setCanceled(true);
                }
            } else if (event instanceof LivingHurtEvent) {
                LivingHurtEvent _hurt2 = (LivingHurtEvent)event;
                _hurt2.setAmount((float)(amount * 1.05));
            }
        }
    }
}

