package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModEntities;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import com.besson.manors_bounty.init.ItemsPlain;

public class ThrownBresseChickenEggHittingProcedure {
    public static void execute(LevelAccessor world, Entity immediatesourceentity) {
        if (immediatesourceentity == null) {
            return;
        }
        if (world instanceof ServerLevel) {
            ((ServerLevel)world).sendParticles((ParticleOptions)new ItemParticleOption(ParticleTypes.ITEM, new ItemStack((ItemLike)ItemsPlain.BRESSE_CHICKEN_EGG.get())), immediatesourceentity.getX(), immediatesourceentity.getY(), immediatesourceentity.getZ(), 5, 0.1, -0.1, 0.1, 0.1);
        }
        if (Math.random() < 0.0625 && world instanceof ServerLevel) {
            ServerLevel _level = (ServerLevel)world;
            Entity entityToSpawn = ((EntityType)ManorsBountyModEntities.BRESSE_CHICKEN.get()).spawn(_level, BlockPos.containing((double)immediatesourceentity.getX(), (double)immediatesourceentity.getY(), (double)immediatesourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
            if (entityToSpawn != null) {
                entityToSpawn.setYRot(world.getRandom().nextFloat() * 360.0f);
                if (entityToSpawn instanceof AgeableMob) {
                    AgeableMob ageableMob = (AgeableMob)entityToSpawn;
                    ageableMob.setAge(-24000);
                }
            }
        }
    }
}

