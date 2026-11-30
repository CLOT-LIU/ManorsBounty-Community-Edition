package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class RosaHedgeMobEffect
extends MobEffect {
    public RosaHedgeMobEffect() {
        super(MobEffectCategory.NEUTRAL, -26215);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

