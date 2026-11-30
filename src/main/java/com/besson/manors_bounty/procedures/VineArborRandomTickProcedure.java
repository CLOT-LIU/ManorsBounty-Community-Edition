package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class VineArborRandomTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        int n;
        Property _getip96;
        Property _getip92;
        int n2;
        Property _getip46;
        Property _getip42;
        IntegerProperty _integerProp;
        Property property;
        BlockState _bs;
        BlockPos _pos;
        int n3;
        Property property2 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
        if (property2 instanceof IntegerProperty) {
            IntegerProperty _getip1 = (IntegerProperty)property2;
            n3 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip1);
        } else {
            n3 = -1;
        }
        if (n3 == 1) {
            if (Math.random() < 0.33) {
                int n4;
                Property property3 = blockstate.getBlock().getStateDefinition().getProperty("age");
                if (property3 instanceof IntegerProperty) {
                    IntegerProperty _getip3 = (IntegerProperty)property3;
                    n4 = (Integer)blockstate.getValue((Property)_getip3);
                } else {
                    n4 = -1;
                }
                if (n4 < 2) {
                    int n5;
                    Property _value;
                    int n6;
                    Property _value2;
                    int n7;
                    Property _value3;
                    int n8;
                    Property property4 = world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                    if (property4 instanceof IntegerProperty) {
                        IntegerProperty _getip5 = (IntegerProperty)property4;
                        n8 = (Integer)world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getValue((Property)_getip5);
                    } else {
                        n8 = -1;
                    }
                    if (n8 == 0 && world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n9;
                        int _value4 = 1;
                        _pos = BlockPos.containing((double)(x + 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value4)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value4)), 3);
                        }
                        Property _ageProp1 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp1 instanceof IntegerProperty) {
                            IntegerProperty _getip10 = (IntegerProperty)_ageProp1;
                            n9 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip10);
                        } else {
                            n9 = -1;
                        }
                        _value4 = n9 + 1;
                        _pos = BlockPos.containing((double)(x + 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value4)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value4)), 3);
                        }
                    }
                    if ((_value3 = world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                        IntegerProperty _getip13 = (IntegerProperty)_value3;
                        n7 = (Integer)world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getValue((Property)_getip13);
                    } else {
                        n7 = -1;
                    }
                    if (n7 == 0 && world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n10;
                        int _value5 = 1;
                        _pos = BlockPos.containing((double)(x - 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value5)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value5)), 3);
                        }
                        Property _ageProp2 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp2 instanceof IntegerProperty) {
                            IntegerProperty _getip18 = (IntegerProperty)_ageProp2;
                            n10 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip18);
                        } else {
                            n10 = -1;
                        }
                        _value5 = n10 + 1;
                        _pos = BlockPos.containing((double)(x - 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value5)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value5)), 3);
                        }
                    }
                    if ((_value2 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                        IntegerProperty _getip21 = (IntegerProperty)_value2;
                        n6 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getValue((Property)_getip21);
                    } else {
                        n6 = -1;
                    }
                    if (n6 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n11;
                        int _value6 = 1;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z + 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value6)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value6)), 3);
                        }
                        Property _ageProp3 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp3 instanceof IntegerProperty) {
                            IntegerProperty _getip26 = (IntegerProperty)_ageProp3;
                            n11 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip26);
                        } else {
                            n11 = -1;
                        }
                        _value6 = n11 + 1;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z + 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value6)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value6)), 3);
                        }
                    }
                    if ((_value = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                        IntegerProperty _getip29 = (IntegerProperty)_value;
                        n5 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getValue((Property)_getip29);
                    } else {
                        n5 = -1;
                    }
                    if (n5 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n12;
                        int _value7 = 1;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z - 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value7)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value7)), 3);
                        }
                        Property _ageProp4 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp4 instanceof IntegerProperty) {
                            IntegerProperty _getip34 = (IntegerProperty)_ageProp4;
                            n12 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip34);
                        } else {
                            n12 = -1;
                        }
                        _value7 = n12 + 1;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z - 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value7)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value7)), 3);
                        }
                    }
                }
            }
            if (Math.random() < 0.35) {
                if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).canBeReplaced()) {
                    world.setBlock(BlockPos.containing((double)x, (double)(y - 1.0), (double)z), ((Block)ManorsBountyModBlocks.GRAPE_CROP.get()).defaultBlockState(), 3);
                } else if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock() == ManorsBountyModBlocks.GRAPE_CROP.get()) {
                    int n13;
                    Property _value = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                    if (_value instanceof IntegerProperty) {
                        _getip42 = (IntegerProperty)_value;
                        n13 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue(_getip42);
                    } else {
                        n13 = -1;
                    }
                    if (n13 == 0) {
                        int _value8 = 1;
                        _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value8)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value8)), 3);
                        }
                        _value8 = 1;
                        _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value8)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value8)), 3);
                        }
                    } else {
                        int n14;
                        _value = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                        if (_value instanceof IntegerProperty) {
                            _getip46 = (IntegerProperty)_value;
                            n14 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue(_getip46);
                        } else {
                            n14 = -1;
                        }
                        if (n14 == 1) {
                            int _value9;
                            if (Math.random() > ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_variant_chance) {
                                _value9 = 2;
                                _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                                _bs = world.getBlockState(_pos);
                                property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                                if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value9)) {
                                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value9)), 3);
                                }
                            } else {
                                _value9 = 3;
                                _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                                _bs = world.getBlockState(_pos);
                                property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                                if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value9)) {
                                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value9)), 3);
                                }
                            }
                            _value9 = 2;
                            _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property = _bs.getBlock().getStateDefinition().getProperty("age");
                            if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value9)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value9)), 3);
                            }
                        }
                    }
                }
            }
        }
        if ((_getip42 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
            IntegerProperty _getip51 = (IntegerProperty)_getip42;
            n2 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip51);
        } else {
            n2 = -1;
        }
        if (n2 == 2) {
            if (Math.random() < 0.33) {
                int n15;
                _getip46 = blockstate.getBlock().getStateDefinition().getProperty("age");
                if (_getip46 instanceof IntegerProperty) {
                    IntegerProperty _getip53 = (IntegerProperty)_getip46;
                    n15 = (Integer)blockstate.getValue((Property)_getip53);
                } else {
                    n15 = -1;
                }
                if (n15 < 2) {
                    int n16;
                    Property _value;
                    int n17;
                    Property _value10;
                    int n18;
                    Property _value11;
                    int n19;
                    Property _value12 = world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                    if (_value12 instanceof IntegerProperty) {
                        IntegerProperty _getip55 = (IntegerProperty)_value12;
                        n19 = (Integer)world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getValue((Property)_getip55);
                    } else {
                        n19 = -1;
                    }
                    if (n19 == 0 && world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n20;
                        int _value13 = 2;
                        _pos = BlockPos.containing((double)(x + 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value13)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value13)), 3);
                        }
                        Property _ageProp5 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp5 instanceof IntegerProperty) {
                            IntegerProperty _getip60 = (IntegerProperty)_ageProp5;
                            n20 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip60);
                        } else {
                            n20 = -1;
                        }
                        _value13 = n20 + 1;
                        _pos = BlockPos.containing((double)(x + 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value13)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value13)), 3);
                        }
                    }
                    if ((_value11 = world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                        IntegerProperty _getip63 = (IntegerProperty)_value11;
                        n18 = (Integer)world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getValue((Property)_getip63);
                    } else {
                        n18 = -1;
                    }
                    if (n18 == 0 && world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n21;
                        int _value14 = 2;
                        _pos = BlockPos.containing((double)(x - 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value14)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value14)), 3);
                        }
                        Property _ageProp6 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp6 instanceof IntegerProperty) {
                            IntegerProperty _getip68 = (IntegerProperty)_ageProp6;
                            n21 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip68);
                        } else {
                            n21 = -1;
                        }
                        _value14 = n21 + 1;
                        _pos = BlockPos.containing((double)(x - 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value14)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value14)), 3);
                        }
                    }
                    if ((_value10 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                        IntegerProperty _getip71 = (IntegerProperty)_value10;
                        n17 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getValue((Property)_getip71);
                    } else {
                        n17 = -1;
                    }
                    if (n17 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n22;
                        int _value15 = 2;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z + 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value15)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value15)), 3);
                        }
                        Property _ageProp7 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp7 instanceof IntegerProperty) {
                            IntegerProperty _getip76 = (IntegerProperty)_ageProp7;
                            n22 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip76);
                        } else {
                            n22 = -1;
                        }
                        _value15 = n22 + 1;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z + 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value15)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value15)), 3);
                        }
                    }
                    if ((_value = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                        IntegerProperty _getip79 = (IntegerProperty)_value;
                        n16 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getValue((Property)_getip79);
                    } else {
                        n16 = -1;
                    }
                    if (n16 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n23;
                        int _value16 = 2;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z - 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value16)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value16)), 3);
                        }
                        Property _ageProp8 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp8 instanceof IntegerProperty) {
                            IntegerProperty _getip84 = (IntegerProperty)_ageProp8;
                            n23 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip84);
                        } else {
                            n23 = -1;
                        }
                        _value16 = n23 + 1;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z - 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value16)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value16)), 3);
                        }
                    }
                }
            }
            if (Math.random() < 0.35) {
                if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).canBeReplaced()) {
                    world.setBlock(BlockPos.containing((double)x, (double)(y - 1.0), (double)z), ((Block)ManorsBountyModBlocks.PASSION_FRUIT_CROP.get()).defaultBlockState(), 3);
                } else if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock() == ManorsBountyModBlocks.PASSION_FRUIT_CROP.get()) {
                    int n24;
                    Property _value = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                    if (_value instanceof IntegerProperty) {
                        _getip92 = (IntegerProperty)_value;
                        n24 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue(_getip92);
                    } else {
                        n24 = -1;
                    }
                    if (n24 == 0) {
                        int _value17 = 1;
                        _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value17)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value17)), 3);
                        }
                        _value17 = 1;
                        _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value17)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value17)), 3);
                        }
                    } else {
                        int n25;
                        _value = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                        if (_value instanceof IntegerProperty) {
                            _getip96 = (IntegerProperty)_value;
                            n25 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue(_getip96);
                        } else {
                            n25 = -1;
                        }
                        if (n25 == 1) {
                            int _value18 = 2;
                            _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value18)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value18)), 3);
                            }
                            _value18 = 2;
                            _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property = _bs.getBlock().getStateDefinition().getProperty("age");
                            if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value18)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value18)), 3);
                            }
                        }
                    }
                }
            }
        }
        if ((_getip92 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
            IntegerProperty _getip100 = (IntegerProperty)_getip92;
            n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip100);
        } else {
            n = -1;
        }
        if (n == 3) {
            if (Math.random() < 0.33) {
                int n26;
                _getip96 = blockstate.getBlock().getStateDefinition().getProperty("age");
                if (_getip96 instanceof IntegerProperty) {
                    IntegerProperty _getip102 = (IntegerProperty)_getip96;
                    n26 = (Integer)blockstate.getValue((Property)_getip102);
                } else {
                    n26 = -1;
                }
                if (n26 < 2) {
                    int n27;
                    Property _value;
                    int n28;
                    Property _value19;
                    int n29;
                    Property _value20;
                    int n30;
                    Property _value21 = world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                    if (_value21 instanceof IntegerProperty) {
                        IntegerProperty _getip104 = (IntegerProperty)_value21;
                        n30 = (Integer)world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getValue((Property)_getip104);
                    } else {
                        n30 = -1;
                    }
                    if (n30 == 0 && world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n31;
                        int _value22 = 3;
                        _pos = BlockPos.containing((double)(x + 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value22)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value22)), 3);
                        }
                        Property _ageProp9 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp9 instanceof IntegerProperty) {
                            IntegerProperty _getip109 = (IntegerProperty)_ageProp9;
                            n31 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip109);
                        } else {
                            n31 = -1;
                        }
                        _value22 = n31 + 1;
                        _pos = BlockPos.containing((double)(x + 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value22)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value22)), 3);
                        }
                    }
                    if ((_value20 = world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                        IntegerProperty _getip112 = (IntegerProperty)_value20;
                        n29 = (Integer)world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getValue((Property)_getip112);
                    } else {
                        n29 = -1;
                    }
                    if (n29 == 0 && world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n32;
                        int _value23 = 3;
                        _pos = BlockPos.containing((double)(x - 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value23)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value23)), 3);
                        }
                        Property _ageProp10 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp10 instanceof IntegerProperty) {
                            IntegerProperty _getip117 = (IntegerProperty)_ageProp10;
                            n32 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip117);
                        } else {
                            n32 = -1;
                        }
                        _value23 = n32 + 1;
                        _pos = BlockPos.containing((double)(x - 1.0), (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value23)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value23)), 3);
                        }
                    }
                    if ((_value19 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                        IntegerProperty _getip120 = (IntegerProperty)_value19;
                        n28 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getValue((Property)_getip120);
                    } else {
                        n28 = -1;
                    }
                    if (n28 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n33;
                        int _value24 = 3;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z + 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value24)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value24)), 3);
                        }
                        Property _ageProp11 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp11 instanceof IntegerProperty) {
                            IntegerProperty _getip125 = (IntegerProperty)_ageProp11;
                            n33 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip125);
                        } else {
                            n33 = -1;
                        }
                        _value24 = n33 + 1;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z + 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value24)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value24)), 3);
                        }
                    }
                    if ((_value = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                        IntegerProperty _getip128 = (IntegerProperty)_value;
                        n27 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getValue((Property)_getip128);
                    } else {
                        n27 = -1;
                    }
                    if (n27 == 0 && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock() == ManorsBountyModBlocks.VINE_ARBOR.get()) {
                        int n34;
                        int _value25 = 3;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z - 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value25)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value25)), 3);
                        }
                        Property _ageProp12 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                        if (_ageProp12 instanceof IntegerProperty) {
                            IntegerProperty _getip133 = (IntegerProperty)_ageProp12;
                            n34 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip133);
                        } else {
                            n34 = -1;
                        }
                        _value25 = n34 + 1;
                        _pos = BlockPos.containing((double)x, (double)y, (double)(z - 1.0));
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value25)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value25)), 3);
                        }
                    }
                }
            }
            if (Math.random() < 0.35) {
                if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).canBeReplaced()) {
                    world.setBlock(BlockPos.containing((double)x, (double)(y - 1.0), (double)z), ((Block)ManorsBountyModBlocks.CUCUMBER_CROP.get()).defaultBlockState(), 3);
                } else if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock() == ManorsBountyModBlocks.CUCUMBER_CROP.get()) {
                    int n35;
                    Property _value = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                    if (_value instanceof IntegerProperty) {
                        IntegerProperty _getip141 = (IntegerProperty)_value;
                        n35 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue((Property)_getip141);
                    } else {
                        n35 = -1;
                    }
                    if (n35 == 0) {
                        int _value26 = 1;
                        _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value26)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value26)), 3);
                        }
                        _value26 = 1;
                        _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value26)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value26)), 3);
                        }
                    } else {
                        int n36;
                        _value = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                        if (_value instanceof IntegerProperty) {
                            IntegerProperty _getip145 = (IntegerProperty)_value;
                            n36 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue((Property)_getip145);
                        } else {
                            n36 = -1;
                        }
                        if (n36 == 1) {
                            int _value27 = 2;
                            _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value27)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value27)), 3);
                            }
                            _value27 = 2;
                            _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                            _bs = world.getBlockState(_pos);
                            property = _bs.getBlock().getStateDefinition().getProperty("age");
                            if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value27)) {
                                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value27)), 3);
                            }
                        }
                    }
                }
            }
        }
    }
}

