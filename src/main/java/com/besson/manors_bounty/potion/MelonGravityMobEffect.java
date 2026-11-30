package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.common.ForgeMod;

public class MelonGravityMobEffect
extends MobEffect {
    public MelonGravityMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -7149951);
        this.addAttributeModifier(Attributes.KNOCKBACK_RESISTANCE, "ea48dfb3-8852-36b1-ae1c-7952816075a8", 0.08, AttributeModifier.Operation.ADDITION);
        this.addAttributeModifier((Attribute)ForgeMod.STEP_HEIGHT_ADDITION.get(), "49a5bcd0-eec5-32e3-adf7-b6b2ea076327", 0.15, AttributeModifier.Operation.ADDITION);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

