package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import com.besson.manors_bounty.init.BlocksPart1;

public class BlackDirtRandomTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        boolean found = false;
        double sx = 0.0;
        double sy = 0.0;
        double sz = 0.0;
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() == Blocks.SNOW) {
            world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), ((Block)BlocksPart1.SNOWY_BLACK_DIRT.get()).defaultBlockState(), 3);
        } else if (Math.random() < ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).black_dirt_grow_truffle_chance && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() == BlocksPart1.SCOTS_PINE_LOG.get()) {
            sx = -1.0;
            found = false;
            for (int index0 = 0; index0 < 3; ++index0) {
                sy = 1.0;
                for (int index1 = 0; index1 < 3; ++index1) {
                    sz = -1.0;
                    for (int index2 = 0; index2 < 3; ++index2) {
                        if (world.getBlockState(BlockPos.containing((double)(x + sx), (double)(y + sy), (double)(z + sz))).getBlock() == BlocksPart1.SCOTS_PINE_LEAVES.get()) {
                            int n;
                            Property property = world.getBlockState(BlockPos.containing((double)(x + sx), (double)(y + sy), (double)(z + sz))).getBlock().getStateDefinition().getProperty("blockstate");
                            if (property instanceof IntegerProperty) {
                                IntegerProperty _getip8 = (IntegerProperty)property;
                                n = (Integer)world.getBlockState(BlockPos.containing((double)(x + sx), (double)(y + sy), (double)(z + sz))).getValue((Property)_getip8);
                            } else {
                                n = -1;
                            }
                            if (n < 2) {
                                found = true;
                            }
                        }
                        sz += 1.0;
                    }
                    sy += 1.0;
                }
                sx += 1.0;
            }
            if (found) {
                world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), ((Block)BlocksPart1.BLACK_DIRT_TRUFFLE.get()).defaultBlockState(), 3);
            }
        }
    }
}

