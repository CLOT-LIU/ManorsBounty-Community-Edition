package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class RutinLemoneneMobEffect
extends MobEffect {
    public RutinLemoneneMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -13261);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

