package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class DebrishroomTouchProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        int n;
        Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip1 = (IntegerProperty)property;
            n = (Integer)blockstate.getValue((Property)_getip1);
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
        }
    }
}

