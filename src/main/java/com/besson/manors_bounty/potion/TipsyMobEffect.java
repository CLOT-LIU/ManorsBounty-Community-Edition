package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class TipsyMobEffect
extends MobEffect {
    public TipsyMobEffect() {
        super(MobEffectCategory.NEUTRAL, -26113);
        this.addAttributeModifier(Attributes.MOVEMENT_SPEED, "a6045a80-dac8-3884-92a5-f3a0d1fcf653", -0.05, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier(Attributes.ATTACK_DAMAGE, "dc494895-70bc-3bf1-b433-9d3e3ccd267f", 0.025, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

