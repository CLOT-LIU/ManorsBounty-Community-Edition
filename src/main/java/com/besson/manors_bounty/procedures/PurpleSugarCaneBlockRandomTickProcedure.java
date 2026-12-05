package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import com.besson.manors_bounty.init.BlocksPart4;

public class PurpleSugarCaneBlockRandomTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).canBeReplaced()) {
            int n;
            Property property = blockstate.getBlock().getStateDefinition().getProperty("age");
            if (property instanceof IntegerProperty) {
                IntegerProperty _getip3 = (IntegerProperty)property;
                n = (Integer)blockstate.getValue((Property)_getip3);
            } else {
                n = -1;
            }
            if (n < 7 && Math.random() < 0.33) {
                int n2;
                int n3;
                IntegerProperty _integerProp;
                int _value = 1;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property property2 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (property2 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property2).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
                world.setBlock(BlockPos.containing((double)x, (double)(y + 1.0), (double)z), ((Block)BlocksPart4.PURPLE_SUGAR_CANE_BLOCK.get()).defaultBlockState(), 3);
                Property _ageProp1 = blockstate.getBlock().getStateDefinition().getProperty("age");
                if (_ageProp1 instanceof IntegerProperty) {
                    IntegerProperty _getip7 = (IntegerProperty)_ageProp1;
                    n3 = (Integer)blockstate.getValue((Property)_getip7);
                } else {
                    n3 = -1;
                }
                _value = n3 + 1;
                _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                _bs = world.getBlockState(_pos);
                property2 = _bs.getBlock().getStateDefinition().getProperty("age");
                if (property2 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property2).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
                Property _ageProp2 = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("age");
                if (_ageProp2 instanceof IntegerProperty) {
                    IntegerProperty _getip10 = (IntegerProperty)_ageProp2;
                    n2 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip10);
                } else {
                    n2 = -1;
                }
                if (n2 >= 5 && Math.random() < 0.25) {
                    IntegerProperty _integerProp2;
                    int _value2 = 7;
                    BlockPos _pos2 = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                    BlockState _bs2 = world.getBlockState(_pos2);
                    Property property3 = _bs2.getBlock().getStateDefinition().getProperty("age");
                    if (property3 instanceof IntegerProperty && (_integerProp2 = (IntegerProperty)property3).getPossibleValues().contains(_value2)) {
                        world.setBlock(_pos2, (BlockState)_bs2.setValue((Property)_integerProp2, Integer.valueOf(_value2)), 3);
                    }
                }
            }
        }
    }
}

