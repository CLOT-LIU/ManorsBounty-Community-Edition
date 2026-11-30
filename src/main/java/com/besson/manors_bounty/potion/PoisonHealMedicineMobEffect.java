package com.besson.manors_bounty.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class PoisonHealMedicineMobEffect
extends MobEffect {
    public PoisonHealMedicineMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -5291454);
    }

    public void applyEffectTick(LivingEntity entity, int amplifier) {
        entity.heal(1.0f);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        int interval = 160 / (amplifier + 1);
        return interval <= 0 || duration % interval == 0;
    }
}

