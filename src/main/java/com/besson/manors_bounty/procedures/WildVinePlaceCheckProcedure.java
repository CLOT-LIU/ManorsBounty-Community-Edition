package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;

public class WildVinePlaceCheckProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return !world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).canBeReplaced();
    }
}

