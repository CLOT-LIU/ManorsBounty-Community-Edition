package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.procedures.VanillaCropGrowthSpeedProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;

public class VanillaCropGrowthCheckProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, double MaxGrowrhSpeed) {
        if (VanillaCropGrowthSpeedProcedure.execute(world, x, y, z, blockstate) > MaxGrowrhSpeed) {
            return world.getMaxLocalRawBrightness(BlockPos.containing((double)x, (double)y, (double)z)) >= 9 && (long)Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)100) < 100L / (1L + Math.round(25.0 / MaxGrowrhSpeed));
        }
        if (VanillaCropGrowthSpeedProcedure.execute(world, x, y, z, blockstate) <= MaxGrowrhSpeed) {
            return world.getMaxLocalRawBrightness(BlockPos.containing((double)x, (double)y, (double)z)) >= 9 && (long)Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)100) < 100L / (1L + Math.round(25.0 / VanillaCropGrowthSpeedProcedure.execute(world, x, y, z, blockstate)));
        }
        return false;
    }
}

