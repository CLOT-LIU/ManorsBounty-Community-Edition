package com.besson.manors_bounty.potion;

import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class WallnutFirstAidMobEffect
extends MobEffect {
    private static final String NBT_KEY = "WallnutGrantedAbsorption";

    public WallnutFirstAidMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -4223446);
    }

    private static float calcMaxAbsorption(int amplifier, LivingEntity entity) {
        float percent = 0.6f + (float)(amplifier + 1) * 0.15f;
        return (float)Math.floor(percent * entity.getMaxHealth());
    }

    private static float getGranted(LivingEntity entity) {
        return entity.getPersistentData().getFloat(NBT_KEY);
    }

    private static void setGranted(LivingEntity entity, float value) {
        entity.getPersistentData().putFloat(NBT_KEY, value);
    }

    private static void clearGranted(LivingEntity entity) {
        entity.getPersistentData().remove(NBT_KEY);
    }

    public void addAttributeModifiers(LivingEntity entity, AttributeMap attributes, int amplifier) {
        super.addAttributeModifiers(entity, attributes, amplifier);
        float amount = WallnutFirstAidMobEffect.calcMaxAbsorption(amplifier, entity);
        entity.setAbsorptionAmount(entity.getAbsorptionAmount() + amount);
        WallnutFirstAidMobEffect.setGranted(entity, amount);
    }

    public void removeAttributeModifiers(LivingEntity entity, AttributeMap attributes, int amplifier) {
        super.removeAttributeModifiers(entity, attributes, amplifier);
        float granted = WallnutFirstAidMobEffect.getGranted(entity);
        float toRemove = Math.min(granted, entity.getAbsorptionAmount());
        entity.setAbsorptionAmount(Math.max(0.0f, entity.getAbsorptionAmount() - toRemove));
        WallnutFirstAidMobEffect.clearGranted(entity);
    }

    public void applyEffectTick(LivingEntity entity, int amplifier) {
        float granted = WallnutFirstAidMobEffect.getGranted(entity);
        if (granted > 0.0f && entity.getAbsorptionAmount() <= 0.0f) {
            WallnutFirstAidMobEffect.clearGranted(entity);
            entity.removeEffect((MobEffect)this);
        }
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }

    @SubscribeEvent
    public static void onEffectAdded(MobEffectEvent.Added event) {
        MobEffectInstance instance = event.getEffectInstance();
        if (instance.getEffect() == ManorsBountyModMobEffects.WALLNUT_FIRST_AID.get()) {
            LivingEntity entity = event.getEntity();
            MobEffectInstance oldInstance = event.getOldEffectInstance();
            if (oldInstance != null) {
                int currentAmplifier = Math.max(oldInstance.getAmplifier(), instance.getAmplifier());
                float maxAbsorption = WallnutFirstAidMobEffect.calcMaxAbsorption(currentAmplifier, entity);
                float oldGranted = WallnutFirstAidMobEffect.getGranted(entity);
                float otherAbsorption = Math.max(0.0f, entity.getAbsorptionAmount() - Math.min(oldGranted, entity.getAbsorptionAmount()));
                entity.setAbsorptionAmount(otherAbsorption + maxAbsorption);
                WallnutFirstAidMobEffect.setGranted(entity, maxAbsorption);
            }
        }
    }
}

