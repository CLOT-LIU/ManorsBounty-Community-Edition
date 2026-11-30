package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraftforge.common.ForgeMod;

public class SeaTouchMobEffect
extends MobEffect {
    public SeaTouchMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -14572560);
        this.addAttributeModifier((Attribute)ForgeMod.BLOCK_REACH.get(), "b116c57a-54b4-39f2-94c3-6adb282a550a", 0.25, AttributeModifier.Operation.ADDITION);
        this.addAttributeModifier((Attribute)ForgeMod.ENTITY_REACH.get(), "175190b0-f5e2-3484-93e3-e6cdb7490f11", 0.25, AttributeModifier.Operation.ADDITION);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

