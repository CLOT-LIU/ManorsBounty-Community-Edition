package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import com.besson.manors_bounty.init.BlocksPart1;

public class DownBlackFarmlandCheckProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock() == BlocksPart1.RICH_BLACK_DIRT_FARMLAND.get();
    }
}

