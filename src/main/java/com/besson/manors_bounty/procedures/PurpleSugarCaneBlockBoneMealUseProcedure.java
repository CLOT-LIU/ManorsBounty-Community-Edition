package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import com.besson.manors_bounty.init.BlocksPart4;

public class PurpleSugarCaneBlockBoneMealUseProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).canBeReplaced()) {
            int n;
            IntegerProperty _integerProp;
            int _value = 1;
            BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
            BlockState _bs = world.getBlockState(_pos);
            Property property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
            if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value)) {
                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
            }
            world.setBlock(BlockPos.containing((double)x, (double)(y + 1.0), (double)z), ((Block)BlocksPart4.PURPLE_SUGAR_CANE_BLOCK.get()).defaultBlockState(), 3);
            Property _ageProp1 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
            if (_ageProp1 instanceof IntegerProperty) {
                IntegerProperty _getip5 = (IntegerProperty)_ageProp1;
                n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip5);
            } else {
                n = -1;
            }
            if (n < 7) {
                int n2;
                Property _ageProp2 = blockstate.getBlock().getStateDefinition().getProperty("age");
                if (_ageProp2 instanceof IntegerProperty) {
                    IntegerProperty _getip7 = (IntegerProperty)_ageProp2;
                    n2 = (Integer)blockstate.getValue((Property)_getip7);
                } else {
                    n2 = -1;
                }
                int _value2 = n2 + 1;
                _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                _bs = world.getBlockState(_pos);
                Property property2 = _bs.getBlock().getStateDefinition().getProperty("age");
                if (property2 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property2).getPossibleValues().contains(_value2)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value2)), 3);
                }
            } else {
                int _value3 = 7;
                _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                _bs = world.getBlockState(_pos);
                Property property3 = _bs.getBlock().getStateDefinition().getProperty("age");
                if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value3)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value3)), 3);
                }
            }
        }
    }
}

