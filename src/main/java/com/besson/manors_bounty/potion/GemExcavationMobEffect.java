package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class GemExcavationMobEffect
extends MobEffect {
    public GemExcavationMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -7267274);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

