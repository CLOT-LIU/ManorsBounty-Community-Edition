package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.common.ForgeMod;

public class SummerHeatwaveMobEffect
extends MobEffect {
    public SummerHeatwaveMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -17408);
        this.addAttributeModifier(Attributes.MOVEMENT_SPEED, "5da324ae-b1f1-32cb-99b5-cf77b0776bbb", 0.02, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier((Attribute)ForgeMod.SWIM_SPEED.get(), "94bd8e07-663d-359b-b771-c3e91ad3d5ed", 0.04, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

