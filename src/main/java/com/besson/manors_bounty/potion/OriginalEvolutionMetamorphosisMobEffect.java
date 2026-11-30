package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class OriginalEvolutionMetamorphosisMobEffect
extends MobEffect {
    public OriginalEvolutionMetamorphosisMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -1048748);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

