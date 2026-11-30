package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class OriginalEvolutionMobEffect
extends MobEffect {
    public OriginalEvolutionMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -10592990);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

