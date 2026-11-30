package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class NormalWildVineBonemealUseProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        if (Math.random() < 0.66 && world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).canBeReplaced()) {
            if (Math.random() > 0.05) {
                world.setBlock(BlockPos.containing((double)x, (double)(y - 1.0), (double)z), NormalWildVineBonemealUseProcedure.blockStateWithInt(new Object(){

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
                }.with(blockstate, "blockstate", 0), "age", 0), 3);
            } else {
                world.setBlock(BlockPos.containing((double)x, (double)(y - 1.0), (double)z), NormalWildVineBonemealUseProcedure.blockStateWithInt(new Object(){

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
                }.with(blockstate, "blockstate", 2), "age", 2), 3);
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

