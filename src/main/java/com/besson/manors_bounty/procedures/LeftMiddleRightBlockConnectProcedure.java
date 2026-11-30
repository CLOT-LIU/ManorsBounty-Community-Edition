package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class LeftMiddleRightBlockConnectProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, String block_tag) {
        if (block_tag == null || block_tag.isEmpty()) {
            return;
        }
        BlockPos pos = BlockPos.containing((double)x, (double)y, (double)z);
        BlockState state = world.getBlockState(pos);
        Direction facing = LeftMiddleRightBlockConnectProcedure.getFacing(state);
        if (facing.getAxis() == Direction.Axis.Y) {
            return;
        }
        Direction rightDir = facing.getClockWise();
        Direction leftDir = facing.getCounterClockWise();
        ResourceLocation tagLocation = ResourceLocation.parse(block_tag);
        boolean hasRight = LeftMiddleRightBlockConnectProcedure.isSameLightFacing(world, pos.relative(rightDir), facing, tagLocation);
        boolean hasLeft = LeftMiddleRightBlockConnectProcedure.isSameLightFacing(world, pos.relative(leftDir), facing, tagLocation);
        int current = LeftMiddleRightBlockConnectProcedure.getBlockStateValue(state);
        int newValue = hasLeft && hasRight ? (LeftMiddleRightBlockConnectProcedure.isPoweredState(current) ? 5 : 4) : (hasLeft ? (LeftMiddleRightBlockConnectProcedure.isPoweredState(current) ? 3 : 2) : (hasRight ? (LeftMiddleRightBlockConnectProcedure.isPoweredState(current) ? 7 : 6) : (LeftMiddleRightBlockConnectProcedure.isPoweredState(current) ? 1 : 0)));
        LeftMiddleRightBlockConnectProcedure.setBlockStateValue(world, pos, state, newValue);
    }

    private static boolean isPoweredState(int value) {
        return value == 1 || value == 3 || value == 5 || value == 7;
    }

    private static Direction getFacing(BlockState state) {
        if (state.hasProperty((Property)BlockStateProperties.FACING)) {
            return (Direction)state.getValue((Property)BlockStateProperties.FACING);
        }
        if (state.hasProperty((Property)BlockStateProperties.HORIZONTAL_FACING)) {
            return (Direction)state.getValue((Property)BlockStateProperties.HORIZONTAL_FACING);
        }
        if (state.hasProperty((Property)BlockStateProperties.AXIS)) {
            return Direction.fromAxisAndDirection((Direction.Axis)((Direction.Axis)state.getValue((Property)BlockStateProperties.AXIS)), (Direction.AxisDirection)Direction.AxisDirection.POSITIVE);
        }
        return Direction.NORTH;
    }

    private static boolean isSameLightFacing(LevelAccessor world, BlockPos pos, Direction requiredFacing, ResourceLocation tag) {
        BlockState neighbor = world.getBlockState(pos);
        return neighbor.is(BlockTags.create((ResourceLocation)tag)) && LeftMiddleRightBlockConnectProcedure.getFacing(neighbor) == requiredFacing;
    }

    private static int getBlockStateValue(BlockState state) {
        StateDefinition def = state.getBlock().getStateDefinition();
        Property prop = def.getProperty("blockstate");
        if (prop instanceof IntegerProperty) {
            IntegerProperty ip = (IntegerProperty)prop;
            return (Integer)state.getValue((Property)ip);
        }
        return -1;
    }

    private static void setBlockStateValue(LevelAccessor world, BlockPos pos, BlockState state, int value) {
        IntegerProperty ip;
        StateDefinition def = state.getBlock().getStateDefinition();
        Property prop = def.getProperty("blockstate");
        if (prop instanceof IntegerProperty && (ip = (IntegerProperty)prop).getPossibleValues().contains(value)) {
            world.setBlock(pos, (BlockState)state.setValue((Property)ip, Integer.valueOf(value)), 3);
        }
    }
}

