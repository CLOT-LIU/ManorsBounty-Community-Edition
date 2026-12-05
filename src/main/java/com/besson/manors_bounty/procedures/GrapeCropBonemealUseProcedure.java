package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import com.besson.manors_bounty.init.BlocksPart3;

public class GrapeCropBonemealUseProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (Math.random() < 0.45) {
            if (world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).canBeReplaced()) {
                world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), ((Block)BlocksPart3.GRAPE_CROP.get()).defaultBlockState(), 3);
            } else if (world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock() == BlocksPart3.GRAPE_CROP.get()) {
                int n;
                Property property = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                if (property instanceof IntegerProperty) {
                    IntegerProperty _getip6 = (IntegerProperty)property;
                    n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip6);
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
                    _value = 1;
                    _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    _bs = world.getBlockState(_pos);
                    property2 = _bs.getBlock().getStateDefinition().getProperty("age");
                    if (property2 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property2).getPossibleValues().contains(_value)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                    }
                } else {
                    int n2;
                    Property _value = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                    if (_value instanceof IntegerProperty) {
                        IntegerProperty _getip10 = (IntegerProperty)_value;
                        n2 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip10);
                    } else {
                        n2 = -1;
                    }
                    if (n2 == 1) {
                        IntegerProperty _integerProp;
                        Property property3;
                        BlockState _bs;
                        BlockPos _pos;
                        int _value2;
                        if (Math.random() > ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_variant_chance) {
                            _value2 = 2;
                            _pos = BlockPos.containing((double)x, (double)y, (double)z);
                            _bs = world.getBlockState(_pos);
                            property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value2)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value2)), 3);
                            }
                        } else {
                            _value2 = 3;
                            _pos = BlockPos.containing((double)x, (double)y, (double)z);
                            _bs = world.getBlockState(_pos);
                            property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value2)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value2)), 3);
                            }
                        }
                        _value2 = 2;
                        _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property3 = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value2)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value2)), 3);
                        }
                    }
                }
            }
        }
    }
}

