package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import com.besson.manors_bounty.init.BlocksPart3;

public class VineArborUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        block62: {
            IntegerProperty _integerProp;
            block67: {
                int n;
                int n2;
                int n3;
                int n4;
                Property _value;
                block66: {
                    int n5;
                    int n6;
                    int n7;
                    int n8;
                    int n9;
                    Property _getip15;
                    block63: {
                        IntegerProperty _integerProp2;
                        block65: {
                            int n10;
                            int n11;
                            int n12;
                            int n13;
                            Property property;
                            block64: {
                                int n14;
                                int n15;
                                int n16;
                                int n17;
                                int n18;
                                Property _getip3;
                                block59: {
                                    IntegerProperty _integerProp3;
                                    block61: {
                                        block60: {
                                            int n19;
                                            int n20;
                                            int n21;
                                            int n22;
                                            Property property2 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                                            if (property2 instanceof IntegerProperty) {
                                                IntegerProperty _getip1 = (IntegerProperty)property2;
                                                n22 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip1);
                                            } else {
                                                n22 = -1;
                                            }
                                            if (n22 != 0) break block59;
                                            Property property3 = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                                            if (property3 instanceof IntegerProperty) {
                                                _getip3 = (IntegerProperty)property3;
                                                n21 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue(_getip3);
                                            } else {
                                                n21 = -1;
                                            }
                                            if (n21 == 2) break block60;
                                            property3 = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                                            if (property3 instanceof IntegerProperty) {
                                                IntegerProperty _getip5 = (IntegerProperty)property3;
                                                n20 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue((Property)_getip5);
                                            } else {
                                                n20 = -1;
                                            }
                                            if (n20 == 4) break block60;
                                            property3 = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                                            if (property3 instanceof IntegerProperty) {
                                                IntegerProperty _getip7 = (IntegerProperty)property3;
                                                n19 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue((Property)_getip7);
                                            } else {
                                                n19 = -1;
                                            }
                                            if (n19 != 6) break block61;
                                        }
                                        if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock() == BlocksPart3.VINE_STAKE.get()) break block62;
                                    }
                                    int _value2 = 0;
                                    BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                                    BlockState _bs = world.getBlockState(_pos);
                                    Property property4 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                                    if (property4 instanceof IntegerProperty && (_integerProp3 = (IntegerProperty)property4).getPossibleValues().contains(_value2)) {
                                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp3, Integer.valueOf(_value2)), 3);
                                    }
                                    _value2 = 0;
                                    _pos = BlockPos.containing((double)x, (double)y, (double)z);
                                    _bs = world.getBlockState(_pos);
                                    property4 = _bs.getBlock().getStateDefinition().getProperty("age");
                                    if (property4 instanceof IntegerProperty && (_integerProp3 = (IntegerProperty)property4).getPossibleValues().contains(_value2)) {
                                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp3, Integer.valueOf(_value2)), 3);
                                    }
                                    break block62;
                                }
                                _getip3 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                                if (_getip3 instanceof IntegerProperty) {
                                    IntegerProperty _getip13 = (IntegerProperty)_getip3;
                                    n18 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip13);
                                } else {
                                    n18 = -1;
                                }
                                if (n18 != 1) break block63;
                                property = world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                                if (property instanceof IntegerProperty) {
                                    _getip15 = (IntegerProperty)property;
                                    n17 = (Integer)world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getValue(_getip15);
                                } else {
                                    n17 = -1;
                                }
                                if (n17 == 0) break block64;
                                property = world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                                if (property instanceof IntegerProperty) {
                                    IntegerProperty _getip17 = (IntegerProperty)property;
                                    n16 = (Integer)world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getValue((Property)_getip17);
                                } else {
                                    n16 = -1;
                                }
                                if (n16 == 0) break block64;
                                property = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("age");
                                if (property instanceof IntegerProperty) {
                                    IntegerProperty _getip19 = (IntegerProperty)property;
                                    n15 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getValue((Property)_getip19);
                                } else {
                                    n15 = -1;
                                }
                                if (n15 == 0) break block64;
                                property = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("age");
                                if (property instanceof IntegerProperty) {
                                    IntegerProperty _getip21 = (IntegerProperty)property;
                                    n14 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getValue((Property)_getip21);
                                } else {
                                    n14 = -1;
                                }
                                if (n14 != 0) break block65;
                            }
                            if ((property = world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                                IntegerProperty _getip23 = (IntegerProperty)property;
                                n13 = (Integer)world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getValue((Property)_getip23);
                            } else {
                                n13 = -1;
                            }
                            if (n13 > 0) break block62;
                            property = world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                            if (property instanceof IntegerProperty) {
                                IntegerProperty _getip25 = (IntegerProperty)property;
                                n12 = (Integer)world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getValue((Property)_getip25);
                            } else {
                                n12 = -1;
                            }
                            if (n12 > 0) break block62;
                            property = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("blockstate");
                            if (property instanceof IntegerProperty) {
                                IntegerProperty _getip27 = (IntegerProperty)property;
                                n11 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getValue((Property)_getip27);
                            } else {
                                n11 = -1;
                            }
                            if (n11 > 0) break block62;
                            property = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("blockstate");
                            if (property instanceof IntegerProperty) {
                                IntegerProperty _getip29 = (IntegerProperty)property;
                                n10 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getValue((Property)_getip29);
                            } else {
                                n10 = -1;
                            }
                            if (n10 > 0) break block62;
                        }
                        int _value3 = 0;
                        BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        BlockState _bs = world.getBlockState(_pos);
                        Property property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty && (_integerProp2 = (IntegerProperty)property).getPossibleValues().contains(_value3)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp2, Integer.valueOf(_value3)), 3);
                        }
                        _value3 = 0;
                        _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property instanceof IntegerProperty && (_integerProp2 = (IntegerProperty)property).getPossibleValues().contains(_value3)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp2, Integer.valueOf(_value3)), 3);
                        }
                        break block62;
                    }
                    _getip15 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                    if (_getip15 instanceof IntegerProperty) {
                        IntegerProperty _getip33 = (IntegerProperty)_getip15;
                        n9 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip33);
                    } else {
                        n9 = -1;
                    }
                    if (n9 != 2) break block62;
                    _value = world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                    if (_value instanceof IntegerProperty) {
                        IntegerProperty _getip35 = (IntegerProperty)_value;
                        n8 = (Integer)world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getValue((Property)_getip35);
                    } else {
                        n8 = -1;
                    }
                    if (n8 == 1) break block66;
                    _value = world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
                    if (_value instanceof IntegerProperty) {
                        IntegerProperty _getip37 = (IntegerProperty)_value;
                        n7 = (Integer)world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getValue((Property)_getip37);
                    } else {
                        n7 = -1;
                    }
                    if (n7 == 1) break block66;
                    _value = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("age");
                    if (_value instanceof IntegerProperty) {
                        IntegerProperty _getip39 = (IntegerProperty)_value;
                        n6 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getValue((Property)_getip39);
                    } else {
                        n6 = -1;
                    }
                    if (n6 == 1) break block66;
                    _value = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("age");
                    if (_value instanceof IntegerProperty) {
                        IntegerProperty _getip41 = (IntegerProperty)_value;
                        n5 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getValue((Property)_getip41);
                    } else {
                        n5 = -1;
                    }
                    if (n5 != 1) break block67;
                }
                if ((_value = world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
                    IntegerProperty _getip43 = (IntegerProperty)_value;
                    n4 = (Integer)world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getValue((Property)_getip43);
                } else {
                    n4 = -1;
                }
                if (n4 > 0) break block62;
                _value = world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                if (_value instanceof IntegerProperty) {
                    IntegerProperty _getip45 = (IntegerProperty)_value;
                    n3 = (Integer)world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getValue((Property)_getip45);
                } else {
                    n3 = -1;
                }
                if (n3 > 0) break block62;
                _value = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("blockstate");
                if (_value instanceof IntegerProperty) {
                    IntegerProperty _getip47 = (IntegerProperty)_value;
                    n2 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getValue((Property)_getip47);
                } else {
                    n2 = -1;
                }
                if (n2 > 0) break block62;
                _value = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("blockstate");
                if (_value instanceof IntegerProperty) {
                    IntegerProperty _getip49 = (IntegerProperty)_value;
                    n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getValue((Property)_getip49);
                } else {
                    n = -1;
                }
                if (n > 0) break block62;
            }
            int _value = 0;
            BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
            BlockState _bs = world.getBlockState(_pos);
            Property property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
            if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value)) {
                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
            }
            _value = 0;
            _pos = BlockPos.containing((double)x, (double)y, (double)z);
            _bs = world.getBlockState(_pos);
            property = _bs.getBlock().getStateDefinition().getProperty("age");
            if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value)) {
                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
            }
        }
    }
}

