package com.besson.manors_bounty.procedures;

import java.util.Comparator;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class HappyAuraTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, double amplifier) {
        if (entity == null) {
            return;
        }
        if (amplifier >= 2.0) {
            if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate((6.0 + (amplifier + 1.0) * 0.5) / 2.0), e -> true).isEmpty()) {
                Vec3 _center = new Vec3(x, y, z);
                for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate((6.0 + (amplifier + 1.0) * 0.5) / 2.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
                    LivingEntity _entity;
                    if (!(entityiterator instanceof Player) || entityiterator == entity || !(entity instanceof LivingEntity) || (_entity = (LivingEntity)entity).level().isClientSide()) continue;
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.HAPPY_AURA.get(), 100, (int)(amplifier - 2.0), false, true));
                }
            }
            if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate((12.0 + (amplifier + 1.0) * 0.5) / 2.0), e -> true).isEmpty()) {
                Vec3 _center = new Vec3(x, y, z);
                for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate((12.0 + (amplifier + 1.0) * 0.5) / 2.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
                    LivingEntity _entity;
                    LivingEntity _livEnt;
                    if (!(entityiterator instanceof Player) || entityiterator == entity || (double)(entityiterator instanceof LivingEntity && (_livEnt = (LivingEntity)entityiterator).hasEffect((MobEffect)ManorsBountyModMobEffects.HAPPY_AURA.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.HAPPY_AURA.get()).getAmplifier() : 0) != amplifier || !(entity instanceof LivingEntity) || (_entity = (LivingEntity)entity).level().isClientSide()) continue;
                    _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 30, (int)((amplifier + 1.0) * 0.5 - 2.0), false, true));
                }
            }
        }
    }
}

