package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class MomentaryMeteorMobEffect
extends MobEffect {
    public MomentaryMeteorMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -2816);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

