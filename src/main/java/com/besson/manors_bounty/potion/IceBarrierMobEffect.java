package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class IceBarrierMobEffect
extends MobEffect {
    public IceBarrierMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -2886672);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

