package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class KiwingWhereaboutsHurtProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            KiwingWhereaboutsHurtProcedure.execute((Event)event, event.getSource(), (Entity)event.getEntity(), event.getSource().getEntity(), event.getAmount());
        }
    }

    public static void execute(DamageSource damagesource, Entity entity, Entity sourceentity, double amount) {
        KiwingWhereaboutsHurtProcedure.execute(null, damagesource, entity, sourceentity, amount);
    }

    private static void execute(@Nullable Event event, DamageSource damagesource, Entity entity, Entity sourceentity, double amount) {
        LivingEntity _livEnt0;
        if (damagesource == null || entity == null || sourceentity == null) {
            return;
        }
        double time = 0.0;
        double level = 0.0;
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get())) {
            if (sourceentity instanceof LivingEntity) {
                LivingEntity _entity;
                LivingEntity _livEnt;
                time = Math.floor(10 + ((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get()).getAmplifier() : 0) + 1) * 2);
                level = Math.floor(2.0);
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, (int)time, 0, false, false));
                }
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, (int)time, (int)level, false, false));
                }
                if ((double)entity.invulnerableTime < (time += 10.0)) {
                    entity.invulnerableTime = (int)time;
                }
            }
            if (damagesource.is(TagKey.create((ResourceKey)Registries.DAMAGE_TYPE, (ResourceLocation)ResourceLocation.parse("minecraft:is_fall"))) && event instanceof LivingHurtEvent) {
                LivingEntity _livEnt;
                LivingHurtEvent _hurt9 = (LivingHurtEvent)event;
                _hurt9.setAmount((float)(amount * (1.0 - (0.4 + (double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get()).getAmplifier() : 0) + 1) * 0.04))));
            }
        }
    }
}

