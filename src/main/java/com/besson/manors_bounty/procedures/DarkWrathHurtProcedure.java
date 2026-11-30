package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class DarkWrathHurtProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            DarkWrathHurtProcedure.execute((Event)event, (Entity)event.getEntity(), event.getSource().getEntity(), event.getAmount());
        }
    }

    public static void execute(Entity entity, Entity sourceentity, double amount) {
        DarkWrathHurtProcedure.execute(null, entity, sourceentity, amount);
    }

    private static void execute(@Nullable Event event, Entity entity, Entity sourceentity, double amount) {
        LivingEntity _livEnt0;
        if (entity == null || sourceentity == null) {
            return;
        }
        double level = 0.0;
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.DARK_WRATH.get()) && sourceentity instanceof LivingEntity && event instanceof LivingHurtEvent) {
            LivingEntity _livEnt;
            LivingHurtEvent _hurt3 = (LivingHurtEvent)event;
            _hurt3.setAmount((float)(amount * (1.0 + (double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.DARK_WRATH.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.DARK_WRATH.get()).getAmplifier() : 0) + 1) * 0.06)));
        }
    }
}

