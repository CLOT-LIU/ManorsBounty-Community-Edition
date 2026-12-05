package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import com.besson.manors_bounty.init.BlocksPart1;

public class ConcretePowderSoildfyProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (world.getFluidState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).createLegacyBlock().getBlock() == Blocks.AIR || world.getFluidState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).createLegacyBlock().getBlock() == Blocks.AIR || world.getFluidState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).createLegacyBlock().getBlock() == Blocks.AIR || world.getFluidState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).createLegacyBlock().getBlock() == Blocks.AIR || world.getFluidState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).createLegacyBlock().getBlock() == Blocks.AIR) {
            world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), ((Block)BlocksPart1.SNOW_CONCRETE.get()).defaultBlockState(), 3);
        }
    }
}

