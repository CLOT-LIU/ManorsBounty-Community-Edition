package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;

public class PurpleSugarCaneBlockBoneMealCheckProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).canBeReplaced() || world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() == ManorsBountyModBlocks.PURPLE_SUGAR_CANE_BLOCK.get();
    }
}

