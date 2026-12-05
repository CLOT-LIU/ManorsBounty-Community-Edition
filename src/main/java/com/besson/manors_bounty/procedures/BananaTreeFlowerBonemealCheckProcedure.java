package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import com.besson.manors_bounty.init.BlocksPart3;

public class BananaTreeFlowerBonemealCheckProcedure {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        Property property;
        if (!world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).canBeReplaced()) {
            int n;
            if (world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() != BlocksPart3.BANANA_TREE_BUNCH.get()) return false;
            property = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
            if (property instanceof IntegerProperty) {
                IntegerProperty _getip5 = (IntegerProperty)property;
                n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip5);
            } else {
                n = -1;
            }
            if (n >= 2) return false;
        }
        if (!((property = blockstate.getBlock().getStateDefinition().getProperty("age")) instanceof IntegerProperty)) return true;
        IntegerProperty _getip7 = (IntegerProperty)property;
        int n = (Integer)blockstate.getValue((Property)_getip7);
        if (n >= 2) return false;
        return true;
    }
}

