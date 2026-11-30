package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class OriginalEvolutionHurtProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            OriginalEvolutionHurtProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getSource(), (Entity)event.getEntity(), event.getAmount());
        }
    }

    public static void execute(LevelAccessor world, DamageSource damagesource, Entity entity, double amount) {
        OriginalEvolutionHurtProcedure.execute(null, world, damagesource, entity, amount);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, DamageSource damagesource, Entity entity, double amount) {
        LivingEntity _livEnt0;
        if (damagesource == null || entity == null) {
            return;
        }
        double newDamage = 0.0;
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get()) && damagesource.is(TagKey.create((ResourceKey)Registries.DAMAGE_TYPE, (ResourceLocation)ResourceLocation.parse("manors_bounty:metamorphosis")))) {
            LivingEntity _livEnt2;
            if (entity instanceof LivingEntity && (_livEnt2 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION_METAMORPHOSIS.get())) {
                LivingEntity _entity;
                LivingEntity _livEnt;
                LivingEntity _livEnt3;
                newDamage = amount - (amount * ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).original_evolution_amount * (double)((entity instanceof LivingEntity && (_livEnt3 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get()) ? _livEnt3.getEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get()).getAmplifier() : 0) + 1) + amount * ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).original_evolution_metamorphosis_amount * (double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION_METAMORPHOSIS.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION_METAMORPHOSIS.get()).getAmplifier() : 0) + 1));
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION_METAMORPHOSIS.get(), 300, (entity instanceof LivingEntity && (_livEnt3 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION_METAMORPHOSIS.get()) ? _livEnt3.getEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION_METAMORPHOSIS.get()).getAmplifier() : 0) + 1, false, true));
                }
            } else {
                LivingEntity _entity;
                LivingEntity _livEnt;
                newDamage = amount - amount * ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).original_evolution_amount * (double)((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get()).getAmplifier() : 0) + 1);
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION_METAMORPHOSIS.get(), 300, 0, false, true));
                }
            }
            if (newDamage < amount * 0.1) {
                newDamage = amount * 0.1;
            }
            if (event instanceof LivingHurtEvent) {
                LivingHurtEvent _hurt9 = (LivingHurtEvent)event;
                _hurt9.setAmount((float)newDamage);
            }
        }
    }
}

