package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class VineStakeRandomTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        int n;
        Property property = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip1 = (IntegerProperty)property;
            n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip1);
        } else {
            n = -1;
        }
        if (n == 1) {
            if (Math.random() < 0.33) {
                int n2;
                Property property2 = blockstate.getBlock().getStateDefinition().getProperty("age");
                if (property2 instanceof IntegerProperty) {
                    IntegerProperty _getip3 = (IntegerProperty)property2;
                    n2 = (Integer)blockstate.getValue(_getip3);
                } else {
                    n2 = -1;
                }
                if (n2 < 7) {
                    int n3;
                    Property _value;
                    IntegerProperty _integerProp;
                    Property property3;
                    BlockState _bs;
                    BlockPos _pos;
                    int n4;
                    Property property4 = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                    if (property4 instanceof IntegerProperty) {
                        IntegerProperty _getip5 = (IntegerProperty)property4;
                        n4 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip5);
                    } else {
                        n4 = -1;
                    }
                    if (n4 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() == ManorsBountyModBlocks.VINE_STAKE.get()) {
                        int n5;
                        int _value2 = 2;
                        _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value2)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value2)), 3);
                        }
                        _value2 = 1;
                        _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value2)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value2)), 3);
                        }
                        Property _ageProp1 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp1 instanceof IntegerProperty) {
                            IntegerProperty _getip11 = (IntegerProperty)_ageProp1;
                            n5 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip11);
                        } else {
                            n5 = -1;
                        }
                        _value2 = n5 + 1;
                        _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property3 = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value2)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value2)), 3);
                        }
                    }
                    if ((_value = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                        IntegerProperty _getip14 = (IntegerProperty)_value;
                        n3 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip14);
                    } else {
                        n3 = -1;
                    }
                    if (n3 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int _value3 = 1;
                        _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value3)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value3)), 3);
                        }
                        _value3 = 2;
                        _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value3)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value3)), 3);
                        }
                    }
                }
            }
        } else {
            int n6;
            Property _getip3 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
            if (_getip3 instanceof IntegerProperty) {
                IntegerProperty _getip20 = (IntegerProperty)_getip3;
                n6 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip20);
            } else {
                n6 = -1;
            }
            if (n6 == 3) {
                if (Math.random() < 0.33) {
                    int n7;
                    Property _getip14 = blockstate.getBlock().getStateDefinition().getProperty("age");
                    if (_getip14 instanceof IntegerProperty) {
                        IntegerProperty _getip22 = (IntegerProperty)_getip14;
                        n7 = (Integer)blockstate.getValue(_getip22);
                    } else {
                        n7 = -1;
                    }
                    if (n7 < 7) {
                        int n8;
                        Property _value;
                        IntegerProperty _integerProp;
                        Property property5;
                        BlockState _bs;
                        BlockPos _pos;
                        int n9;
                        Property _value4 = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                        if (_value4 instanceof IntegerProperty) {
                            IntegerProperty _getip24 = (IntegerProperty)_value4;
                            n9 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip24);
                        } else {
                            n9 = -1;
                        }
                        if (n9 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() == ManorsBountyModBlocks.VINE_STAKE.get()) {
                            int n10;
                            int _value5 = 4;
                            _pos = BlockPos.containing((double)x, (double)y, (double)z);
                            _bs = world.getBlockState(_pos);
                            property5 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property5 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property5).getPossibleValues().contains(_value5)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value5)), 3);
                            }
                            _value5 = 3;
                            _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property5 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property5 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property5).getPossibleValues().contains(_value5)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value5)), 3);
                            }
                            Property _ageProp2 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                            if (_ageProp2 instanceof IntegerProperty) {
                                IntegerProperty _getip30 = (IntegerProperty)_ageProp2;
                                n10 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip30);
                            } else {
                                n10 = -1;
                            }
                            _value5 = n10 + 1;
                            _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property5 = _bs.getBlock().getStateDefinition().getProperty("age");
                            if (property5 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property5).getPossibleValues().contains(_value5)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value5)), 3);
                            }
                        }
                        if ((_value = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                            IntegerProperty _getip33 = (IntegerProperty)_value;
                            n8 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip33);
                        } else {
                            n8 = -1;
                        }
                        if (n8 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                            int _value6 = 2;
                            _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property5 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property5 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property5).getPossibleValues().contains(_value6)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value6)), 3);
                            }
                            _value6 = 4;
                            _pos = BlockPos.containing((double)x, (double)y, (double)z);
                            _bs = world.getBlockState(_pos);
                            property5 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property5 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property5).getPossibleValues().contains(_value6)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value6)), 3);
                            }
                        }
                    }
                }
            } else {
                int n11;
                Property _getip22 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                if (_getip22 instanceof IntegerProperty) {
                    IntegerProperty _getip39 = (IntegerProperty)_getip22;
                    n11 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip39);
                } else {
                    n11 = -1;
                }
                if (n11 == 5 && Math.random() < 0.33) {
                    int n12;
                    Property _getip33 = blockstate.getBlock().getStateDefinition().getProperty("age");
                    if (_getip33 instanceof IntegerProperty) {
                        IntegerProperty _getip41 = (IntegerProperty)_getip33;
                        n12 = (Integer)blockstate.getValue((Property)_getip41);
                    } else {
                        n12 = -1;
                    }
                    if (n12 < 7) {
                        int n13;
                        Property _value;
                        IntegerProperty _integerProp;
                        Property property6;
                        BlockState _bs;
                        BlockPos _pos;
                        int n14;
                        Property _value7 = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                        if (_value7 instanceof IntegerProperty) {
                            IntegerProperty _getip43 = (IntegerProperty)_value7;
                            n14 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip43);
                        } else {
                            n14 = -1;
                        }
                        if (n14 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() == ManorsBountyModBlocks.VINE_STAKE.get()) {
                            int n15;
                            int _value8 = 6;
                            _pos = BlockPos.containing((double)x, (double)y, (double)z);
                            _bs = world.getBlockState(_pos);
                            property6 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property6 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property6).getPossibleValues().contains(_value8)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value8)), 3);
                            }
                            _value8 = 5;
                            _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property6 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property6 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property6).getPossibleValues().contains(_value8)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value8)), 3);
                            }
                            Property _ageProp3 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                            if (_ageProp3 instanceof IntegerProperty) {
                                IntegerProperty _getip49 = (IntegerProperty)_ageProp3;
                                n15 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip49);
                            } else {
                                n15 = -1;
                            }
                            _value8 = n15 + 1;
                            _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property6 = _bs.getBlock().getStateDefinition().getProperty("age");
                            if (property6 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property6).getPossibleValues().contains(_value8)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value8)), 3);
                            }
                        }
                        if ((_value = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                            IntegerProperty _getip52 = (IntegerProperty)_value;
                            n13 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip52);
                        } else {
                            n13 = -1;
                        }
                        if (n13 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                            int _value9 = 3;
                            _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property6 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property6 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property6).getPossibleValues().contains(_value9)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value9)), 3);
                            }
                            _value9 = 6;
                            _pos = BlockPos.containing((double)x, (double)y, (double)z);
                            _bs = world.getBlockState(_pos);
                            property6 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property6 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property6).getPossibleValues().contains(_value9)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value9)), 3);
                            }
                        }
                    }
                }
            }
        }
    }
}

