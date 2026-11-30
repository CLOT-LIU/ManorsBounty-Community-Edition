package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class SnowVeilMobEffect
extends MobEffect {
    public SnowVeilMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -1);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

