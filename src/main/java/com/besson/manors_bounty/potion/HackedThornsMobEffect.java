package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class HackedThornsMobEffect
extends MobEffect {
    public HackedThornsMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -3818659);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

