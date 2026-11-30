package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class DarkWrathMobEffect
extends MobEffect {
    public DarkWrathMobEffect() {
        super(MobEffectCategory.NEUTRAL, -9548946);
        this.addAttributeModifier(Attributes.ATTACK_DAMAGE, "2c40cc5a-bd4e-3821-b507-c26495b9a618", 0.06, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier(Attributes.MOVEMENT_SPEED, "98ac67c6-0e60-33ef-acc7-a896dfc5ef0f", 0.02, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

