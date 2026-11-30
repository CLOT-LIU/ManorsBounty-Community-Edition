package com.besson.manors_bounty.potion;

import com.besson.manors_bounty.procedures.HappyAuraTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.LevelAccessor;

public class HappyAuraMobEffect
extends MobEffect {
    public HappyAuraMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -5576);
        this.addAttributeModifier(Attributes.ATTACK_SPEED, "74fc1e76-15f2-3e14-b6c2-2bd56f73314c", 0.15, AttributeModifier.Operation.ADDITION);
    }

    public void applyEffectTick(LivingEntity entity, int amplifier) {
        HappyAuraTickProcedure.execute((LevelAccessor)entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity, amplifier);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

