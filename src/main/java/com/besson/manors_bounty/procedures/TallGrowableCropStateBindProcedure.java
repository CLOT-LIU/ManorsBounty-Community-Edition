package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class TallGrowableCropStateBindProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        block11: {
            int n;
            Property property;
            block10: {
                int n2;
                int n3;
                property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                if (property instanceof IntegerProperty) {
                    IntegerProperty _getip1 = (IntegerProperty)property;
                    n3 = (Integer)blockstate.getValue((Property)_getip1);
                } else {
                    n3 = -1;
                }
                if (n3 == 3) break block10;
                property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                if (property instanceof IntegerProperty) {
                    IntegerProperty _getip3 = (IntegerProperty)property;
                    n2 = (Integer)blockstate.getValue((Property)_getip3);
                } else {
                    n2 = -1;
                }
                if (n2 != 2) break block11;
            }
            if ((property = blockstate.getBlock().getStateDefinition().getProperty("age")) instanceof IntegerProperty) {
                IntegerProperty _getip5 = (IntegerProperty)property;
                n = (Integer)blockstate.getValue((Property)_getip5);
            } else {
                n = -1;
            }
            if (n == 0) {
                world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), Blocks.AIR.defaultBlockState(), 3);
            }
        }
    }
}

