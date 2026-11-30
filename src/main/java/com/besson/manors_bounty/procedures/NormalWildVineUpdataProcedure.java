package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class NormalWildVineUpdataProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock() == blockstate.getBlock()) {
            int n;
            Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
            if (property instanceof IntegerProperty) {
                IntegerProperty _getip4 = (IntegerProperty)property;
                n = (Integer)blockstate.getValue((Property)_getip4);
            } else {
                n = -1;
            }
            if (n == 0) {
                IntegerProperty _integerProp;
                int _value = 1;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property property2 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (property2 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property2).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
            } else {
                int n2;
                Property _value = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                if (_value instanceof IntegerProperty) {
                    IntegerProperty _getip7 = (IntegerProperty)_value;
                    n2 = (Integer)blockstate.getValue((Property)_getip7);
                } else {
                    n2 = -1;
                }
                if (n2 == 2) {
                    IntegerProperty _integerProp;
                    int _value2 = 3;
                    BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    BlockState _bs = world.getBlockState(_pos);
                    Property property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value2)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value2)), 3);
                    }
                }
            }
        } else {
            int n;
            Property _value2 = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
            if (_value2 instanceof IntegerProperty) {
                IntegerProperty _getip10 = (IntegerProperty)_value2;
                n = (Integer)blockstate.getValue((Property)_getip10);
            } else {
                n = -1;
            }
            if (n == 1) {
                IntegerProperty _integerProp;
                int _value = 0;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
            } else {
                int n3;
                _value2 = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                if (_value2 instanceof IntegerProperty) {
                    IntegerProperty _getip13 = (IntegerProperty)_value2;
                    n3 = (Integer)blockstate.getValue((Property)_getip13);
                } else {
                    n3 = -1;
                }
                if (n3 == 3) {
                    IntegerProperty _integerProp;
                    int _value = 2;
                    BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    BlockState _bs = world.getBlockState(_pos);
                    Property property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                    }
                }
            }
        }
    }
}

