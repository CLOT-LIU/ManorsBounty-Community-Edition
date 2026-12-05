package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart3;

public class BananaFrondSaplingRandomTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (Math.random() < 0.35 && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).canBeReplaced() && world.getBlockState(BlockPos.containing((double)x, (double)(y + 2.0), (double)z)).canBeReplaced() && world.getBlockState(BlockPos.containing((double)x, (double)(y + 3.0), (double)z)).canBeReplaced() && world.getBlockState(BlockPos.containing((double)x, (double)(y + 4.0), (double)z)).canBeReplaced()) {
            world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), ((Block)BlocksPart3.BANANA_TREE_STALK.get()).defaultBlockState(), 3);
            world.setBlock(BlockPos.containing((double)x, (double)(y + 1.0), (double)z), ((Block)BlocksPart3.BANANA_TREE_STALK.get()).defaultBlockState(), 3);
            world.setBlock(BlockPos.containing((double)x, (double)(y + 2.0), (double)z), ((Block)BlocksPart3.BANANA_TREE_STALK.get()).defaultBlockState(), 3);
            world.setBlock(BlockPos.containing((double)x, (double)(y + 3.0), (double)z), ((Block)BlocksPart3.BANANA_TREE_STALK.get()).defaultBlockState(), 3);
            world.setBlock(BlockPos.containing((double)x, (double)(y + 4.0), (double)z), ((Block)BlocksPart3.BANANA_FROND_BLOCK.get()).defaultBlockState(), 3);
        }
    }
}

