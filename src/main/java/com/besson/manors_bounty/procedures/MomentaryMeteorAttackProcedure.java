package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class MomentaryMeteorAttackProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            MomentaryMeteorAttackProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), (Entity)event.getEntity(), event.getSource().getEntity(), event.getAmount());
        }
    }

    public static void execute(LevelAccessor world, Entity entity, Entity sourceentity, double amount) {
        MomentaryMeteorAttackProcedure.execute(null, world, entity, sourceentity, amount);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity, double amount) {
        LivingEntity _livEnt0;
        if (entity == null || sourceentity == null) {
            return;
        }
        double newDamage = 0.0;
        double maxDamage = 0.0;
        if (sourceentity instanceof LivingEntity && (_livEnt0 = (LivingEntity)sourceentity).hasEffect((MobEffect)ManorsBountyModMobEffects.MOMENTARY_METEOR.get())) {
            float f = sourceentity != null ? entity.distanceTo(sourceentity) : -1.0f;
            if ((double)f <= (double)entity.getBbWidth() * 0.5 + (double)sourceentity.getBbWidth() * 0.5) {
                LivingEntity _livEnt;
                double d = Math.random();
                int n = sourceentity instanceof LivingEntity && (_livEnt = (LivingEntity)sourceentity).hasEffect((MobEffect)ManorsBountyModMobEffects.MOMENTARY_METEOR.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.MOMENTARY_METEOR.get()).getAmplifier() : 0;
                if (d < 0.065 * (double)(n + 1)) {
                    newDamage = amount * 5.0;
                    maxDamage = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).momentary_meteor_max_amount;
                    if (amount > maxDamage) {
                        maxDamage = amount;
                    }
                    if (newDamage > maxDamage) {
                        newDamage = maxDamage;
                    }
                    if (event instanceof LivingHurtEvent) {
                        LivingHurtEvent _hurt5 = (LivingHurtEvent)event;
                        _hurt5.setAmount((float)newDamage);
                    }
                }
            }
        }
    }
}

