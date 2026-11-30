package com.besson.manors_bounty.procedures;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CherryBlossomsWeepingTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (Math.random() < 0.2 && world instanceof ServerLevel) {
            ServerLevel _level = (ServerLevel)world;
            _level.sendParticles((ParticleOptions)ParticleTypes.CHERRY_LEAVES, x, y + (double)entity.getEyeHeight(), z, Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)3), 1.0, 1.0, 1.0, 0.05);
        }
    }
}

