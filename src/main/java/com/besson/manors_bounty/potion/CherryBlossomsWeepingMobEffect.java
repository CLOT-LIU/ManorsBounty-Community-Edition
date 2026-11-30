package com.besson.manors_bounty.potion;

import com.besson.manors_bounty.procedures.CherryBlossomsWeepingTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.LevelAccessor;

public class CherryBlossomsWeepingMobEffect
extends MobEffect {
    public CherryBlossomsWeepingMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -32367);
        this.addAttributeModifier(Attributes.ATTACK_KNOCKBACK, "7b47c19f-33ca-3e5f-b83d-eaa13dbecd27", 0.1, AttributeModifier.Operation.ADDITION);
    }

    public void applyEffectTick(LivingEntity entity, int amplifier) {
        CherryBlossomsWeepingTickProcedure.execute((LevelAccessor)entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

