package com.besson.manors_bounty.procedures;

import java.util.Comparator;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class IridiumSickleAttackEntityProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
        if (entity == null || sourceentity == null) {
            return;
        }
        Vec3 _center = new Vec3(x, y, z);
        for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(2.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
            float f;
            float f2;
            double d;
            if (entityiterator == sourceentity || entityiterator == entity || !(entityiterator instanceof LivingEntity)) continue;
            DamageSource damageSource = new DamageSource((Holder)world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.PLAYER_ATTACK), sourceentity);
            if (sourceentity instanceof LivingEntity) {
                LivingEntity _attributeContext = (LivingEntity)sourceentity;
                d = _attributeContext.getAttributeValue(Attributes.ATTACK_DAMAGE);
            } else {
                d = 0.0;
            }
            if (sourceentity instanceof Player) {
                Player _plr = (Player)sourceentity;
                f2 = _plr.getAttackStrengthScale(0.0f);
            } else {
                f2 = 0.0f;
            }
            double d2 = 0.8 * (double)f2;
            if (sourceentity instanceof Player) {
                Player _plr = (Player)sourceentity;
                f = _plr.getAttackStrengthScale(0.0f);
            } else {
                f = 0.0f;
            }
            entityiterator.hurt(damageSource, (float)(d * (0.2 + d2 * (double)f)));
        }
    }
}

