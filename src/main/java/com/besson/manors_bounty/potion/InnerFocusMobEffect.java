package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.common.ForgeMod;

public class InnerFocusMobEffect
extends MobEffect {
    public InnerFocusMobEffect() {
        super(MobEffectCategory.NEUTRAL, -6926309);
        this.addAttributeModifier(Attributes.MAX_HEALTH, "76273191-4e21-3df5-a18e-535f93981acc", -0.05, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier(Attributes.ATTACK_DAMAGE, "d282b0d4-d4db-327a-9d6f-bff4783b98d8", 0.1, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier(Attributes.ATTACK_KNOCKBACK, "ff9ccbe1-b1ee-34c1-af13-eb3cf103f5a8", 0.075, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier(Attributes.ATTACK_SPEED, "f4da4635-bbb7-3686-bde9-8e3f85ce8591", 0.15, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier(Attributes.MOVEMENT_SPEED, "d819f743-3599-3d33-92f4-f8bdea14a37c", 0.15, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier((Attribute)ForgeMod.SWIM_SPEED.get(), "1d0a01e8-8d66-333a-995b-ffec1d04b591", 0.2, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

