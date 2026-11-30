package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class SuspiciousOreStateTransProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        BooleanProperty _getbp1;
        Property property = blockstate.getBlock().getStateDefinition().getProperty("locked");
        if (!(property instanceof BooleanProperty) || !((Boolean)blockstate.getValue((Property)(_getbp1 = (BooleanProperty)property))).booleanValue()) {
            BlockPos _pos;
            BlockState _bs;
            Property property2;
            IntegerProperty _integerProp;
            int _value = Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)3);
            BlockPos _pos2 = BlockPos.containing((double)x, (double)y, (double)z);
            BlockState _bs2 = world.getBlockState(_pos2);
            Property property3 = _bs2.getBlock().getStateDefinition().getProperty("blockstate");
            if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                world.setBlock(_pos2, (BlockState)_bs2.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
            }
            if ((property2 = (_bs = world.getBlockState(_pos = BlockPos.containing((double)x, (double)y, (double)z))).getBlock().getStateDefinition().getProperty("locked")) instanceof BooleanProperty) {
                BooleanProperty _booleanProp = (BooleanProperty)property2;
                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_booleanProp, Boolean.valueOf(true)), 3);
            }
        }
    }
}

