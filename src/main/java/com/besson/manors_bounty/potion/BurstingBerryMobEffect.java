package com.besson.manors_bounty.potion;

import com.besson.manors_bounty.procedures.BurstingBerryEndProcedure;
import com.besson.manors_bounty.procedures.BurstingBerryStartProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class BurstingBerryMobEffect
extends MobEffect {
    public BurstingBerryMobEffect() {
        super(MobEffectCategory.NEUTRAL, -39271);
        this.addAttributeModifier(Attributes.ATTACK_SPEED, "bf3dfd31-ba4d-3cea-8199-e4f3e8024946", -0.06, AttributeModifier.Operation.ADDITION);
    }

    public void addAttributeModifiers(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
        super.addAttributeModifiers(entity, attributeMap, amplifier);
        BurstingBerryStartProcedure.execute(entity);
    }

    public void removeAttributeModifiers(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
        super.removeAttributeModifiers(entity, attributeMap, amplifier);
        BurstingBerryEndProcedure.execute(entity);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

