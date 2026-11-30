package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class BigPieTrunProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        int n;
        Direction _dir;
        Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip1 = (IntegerProperty)property;
            n = (Integer)blockstate.getValue((Property)_getip1);
        } else {
            n = -1;
        }
        if (n == 0) {
            if (BigPieTrunProcedure.getBlockDirection(world, BlockPos.containing((double)x, (double)y, (double)z)) == Direction.NORTH) {
                DirectionProperty _dp;
                _dir = Direction.SOUTH;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property _property = _bs.getBlock().getStateDefinition().getProperty("facing");
                if (_property instanceof DirectionProperty && (_dp = (DirectionProperty)_property).getPossibleValues().contains(_dir)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_dp, _dir), 3);
                } else {
                    EnumProperty _ap;
                    _property = _bs.getBlock().getStateDefinition().getProperty("axis");
                    if (_property instanceof EnumProperty && (_ap = (EnumProperty)_property).getPossibleValues().contains(_dir.getAxis())) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_ap, _dir.getAxis()), 3);
                    }
                }
            } else if (BigPieTrunProcedure.getBlockDirection(world, BlockPos.containing((double)x, (double)y, (double)z)) == Direction.SOUTH) {
                DirectionProperty _dp;
                _dir = Direction.WEST;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property _property = _bs.getBlock().getStateDefinition().getProperty("facing");
                if (_property instanceof DirectionProperty && (_dp = (DirectionProperty)_property).getPossibleValues().contains(_dir)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_dp, _dir), 3);
                } else {
                    EnumProperty _ap;
                    _property = _bs.getBlock().getStateDefinition().getProperty("axis");
                    if (_property instanceof EnumProperty && (_ap = (EnumProperty)_property).getPossibleValues().contains(_dir.getAxis())) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_ap, _dir.getAxis()), 3);
                    }
                }
            } else if (BigPieTrunProcedure.getBlockDirection(world, BlockPos.containing((double)x, (double)y, (double)z)) == Direction.WEST) {
                DirectionProperty _dp;
                _dir = Direction.EAST;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property _property = _bs.getBlock().getStateDefinition().getProperty("facing");
                if (_property instanceof DirectionProperty && (_dp = (DirectionProperty)_property).getPossibleValues().contains(_dir)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_dp, _dir), 3);
                } else {
                    EnumProperty _ap;
                    _property = _bs.getBlock().getStateDefinition().getProperty("axis");
                    if (_property instanceof EnumProperty && (_ap = (EnumProperty)_property).getPossibleValues().contains(_dir.getAxis())) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_ap, _dir.getAxis()), 3);
                    }
                }
            } else if (BigPieTrunProcedure.getBlockDirection(world, BlockPos.containing((double)x, (double)y, (double)z)) == Direction.EAST) {
                DirectionProperty _dp;
                _dir = Direction.NORTH;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property _property = _bs.getBlock().getStateDefinition().getProperty("facing");
                if (_property instanceof DirectionProperty && (_dp = (DirectionProperty)_property).getPossibleValues().contains(_dir)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_dp, _dir), 3);
                } else {
                    EnumProperty _ap;
                    _property = _bs.getBlock().getStateDefinition().getProperty("axis");
                    if (_property instanceof EnumProperty && (_ap = (EnumProperty)_property).getPossibleValues().contains(_dir.getAxis())) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_ap, _dir.getAxis()), 3);
                    }
                }
            }
        } else {
            int n2;
            Property _pos = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
            if (_pos instanceof IntegerProperty) {
                IntegerProperty _getip15 = (IntegerProperty)_pos;
                n2 = (Integer)blockstate.getValue((Property)_getip15);
            } else {
                n2 = -1;
            }
            if (n2 == 4) {
                IntegerProperty _integerProp;
                int _value = 1;
                BlockPos _pos2 = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos2);
                Property property2 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (property2 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property2).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos2, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
            } else {
                IntegerProperty _integerProp;
                int n3;
                BlockState _bs;
                Property _bsProp = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                if (_bsProp instanceof IntegerProperty) {
                    IntegerProperty _getip18 = (IntegerProperty)_bsProp;
                    n3 = (Integer)blockstate.getValue((Property)_getip18);
                } else {
                    n3 = -1;
                }
                int _value = n3 + 1;
                BlockPos _pos3 = BlockPos.containing((double)x, (double)y, (double)z);
                _bs = world.getBlockState(_pos3);
                Property property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos3, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
            }
        }
    }

    private static Direction getBlockDirection(LevelAccessor world, BlockPos pos) {
        Comparable comparable;
        BlockState blockState = world.getBlockState(pos);
        Property property = blockState.getBlock().getStateDefinition().getProperty("facing");
        if (property != null && (comparable = blockState.getValue(property)) instanceof Direction) {
            Direction direction = (Direction)comparable;
            return direction;
        }
        if (blockState.hasProperty((Property)BlockStateProperties.AXIS)) {
            return Direction.fromAxisAndDirection((Direction.Axis)((Direction.Axis)blockState.getValue((Property)BlockStateProperties.AXIS)), (Direction.AxisDirection)Direction.AxisDirection.POSITIVE);
        }
        if (blockState.hasProperty((Property)BlockStateProperties.HORIZONTAL_AXIS)) {
            return Direction.fromAxisAndDirection((Direction.Axis)((Direction.Axis)blockState.getValue((Property)BlockStateProperties.HORIZONTAL_AXIS)), (Direction.AxisDirection)Direction.AxisDirection.POSITIVE);
        }
        return Direction.NORTH;
    }
}

