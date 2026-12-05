package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import com.besson.manors_bounty.init.BlocksPart5;

public class CornCropBonemealUseProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        if (Math.random() < 0.5 && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).canBeReplaced()) {
            int n;
            Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
            if (property instanceof IntegerProperty) {
                IntegerProperty _getip3 = (IntegerProperty)property;
                n = (Integer)blockstate.getValue((Property)_getip3);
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
                world.setBlock(BlockPos.containing((double)x, (double)(y + 1.0), (double)z), CornCropBonemealUseProcedure.blockStateWithInt(new Object(){

                    /*
                     * Enabled aggressive block sorting
                     */
                    public BlockState with(BlockState _bs, String _property, int _newValue) {
                        BlockState blockState;
                        Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                        if (_prop instanceof IntegerProperty) {
                            IntegerProperty _ip = (IntegerProperty)_prop;
                            if (_prop.getPossibleValues().contains(_newValue)) {
                                blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                return blockState;
                            }
                        }
                        blockState = _bs;
                        return blockState;
                    }
                }.with(((Block)BlocksPart5.CORN_CROP.get()).defaultBlockState(), "blockstate", 3), "age", 1), 3);
            } else {
                int n2;
                Property _value = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                if (_value instanceof IntegerProperty) {
                    IntegerProperty _getip9 = (IntegerProperty)_value;
                    n2 = (Integer)blockstate.getValue((Property)_getip9);
                } else {
                    n2 = -1;
                }
                if (n2 == 3) {
                    IntegerProperty _integerProp;
                    int _value2 = 2;
                    BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    BlockState _bs = world.getBlockState(_pos);
                    Property property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value2)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value2)), 3);
                    }
                    world.setBlock(BlockPos.containing((double)x, (double)(y + 1.0), (double)z), CornCropBonemealUseProcedure.blockStateWithInt(new Object(){

                        /*
                         * Enabled aggressive block sorting
                         */
                        public BlockState with(BlockState _bs, String _property, int _newValue) {
                            BlockState blockState;
                            Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                            if (_prop instanceof IntegerProperty) {
                                IntegerProperty _ip = (IntegerProperty)_prop;
                                if (_prop.getPossibleValues().contains(_newValue)) {
                                    blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                    return blockState;
                                }
                            }
                            blockState = _bs;
                            return blockState;
                        }
                    }.with(((Block)BlocksPart5.CORN_CROP.get()).defaultBlockState(), "blockstate", 3), "age", 2), 3);
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static BlockState blockStateWithInt(BlockState blockState, String property, int newValue) {
        BlockState blockState2;
        Property prop = blockState.getBlock().getStateDefinition().getProperty(property);
        if (prop instanceof IntegerProperty) {
            IntegerProperty ip = (IntegerProperty)prop;
            if (prop.getPossibleValues().contains(newValue)) {
                blockState2 = (BlockState)blockState.setValue((Property)ip, Integer.valueOf(newValue));
                return blockState2;
            }
        }
        blockState2 = blockState;
        return blockState2;
    }
}

