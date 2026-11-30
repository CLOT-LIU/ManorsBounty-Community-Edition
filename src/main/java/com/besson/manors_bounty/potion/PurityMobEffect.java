package com.besson.manors_bounty.potion;

import com.besson.manors_bounty.procedures.PurityStartProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class PurityMobEffect
extends MobEffect {
    public PurityMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -4200571);
    }

    public boolean isInstantenous() {
        return true;
    }

    public void applyInstantenousEffect(Entity source, Entity indirectSource, LivingEntity entity, int amplifier, double health) {
        PurityStartProcedure.execute(entity);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

