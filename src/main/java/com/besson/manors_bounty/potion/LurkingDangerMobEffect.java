package com.besson.manors_bounty.potion;

import com.besson.manors_bounty.procedures.LurkingDangerSneakingProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class LurkingDangerMobEffect
extends MobEffect {
    public LurkingDangerMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -13679602);
    }

    public void applyEffectTick(LivingEntity entity, int amplifier) {
        LurkingDangerSneakingProcedure.execute(entity);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

