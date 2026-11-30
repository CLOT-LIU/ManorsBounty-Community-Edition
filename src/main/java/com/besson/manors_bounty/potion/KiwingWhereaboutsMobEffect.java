package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class KiwingWhereaboutsMobEffect
extends MobEffect {
    public KiwingWhereaboutsMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -7274702);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

