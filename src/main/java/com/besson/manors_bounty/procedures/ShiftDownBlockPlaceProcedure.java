package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class ShiftDownBlockPlaceProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Direction direction, Entity entity, ItemStack itemstack) {
        Level level;
        if (world.isClientSide()) {
            return InteractionResult.PASS;
        }
        if (direction == null || entity == null) {
            return InteractionResult.PASS;
        }
        if (!(entity instanceof Player)) {
            return InteractionResult.PASS;
        }
        Player player = (Player)entity;
        Level level2 = level = world instanceof Level ? (Level)world : null;
        if (level == null) {
            return InteractionResult.PASS;
        }
        BlockState placeBlockState = ShiftDownBlockPlaceProcedure.getBlockStateFromItem(itemstack);
        if (placeBlockState == null || placeBlockState.is(Blocks.AIR)) {
            return InteractionResult.PASS;
        }
        BlockPos placedPos = ShiftDownBlockPlaceProcedure.tryPlaceBlock(level, x, y, z, direction, player, placeBlockState = ShiftDownBlockPlaceProcedure.setBlockFacing(placeBlockState, player));
        if (placedPos != null) {
            if (!player.getAbilities().instabuild) {
                itemstack.shrink(1);
            }
            level.playSound(null, placedPos, placeBlockState.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0f, 1.0f);
            level.sendBlockUpdated(placedPos, world.getBlockState(placedPos), placeBlockState, 3);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    private static BlockState getBlockStateFromItem(ItemStack itemstack) {
        try {
            ResourceLocation blockRegistryName = ResourceLocation.parse(ForgeRegistries.ITEMS.getKey(itemstack.getItem()).toString() + "_block");
            if (ForgeRegistries.BLOCKS.containsKey(blockRegistryName)) {
                return ((Block)ForgeRegistries.BLOCKS.getValue(blockRegistryName)).defaultBlockState();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private static BlockState setBlockFacing(BlockState blockState, Player player) {
        Direction facingDirection = player.getDirection().getOpposite();
        for (Property property : blockState.getProperties()) {
            if (!property.getName().equals("facing") || !(property instanceof DirectionProperty)) continue;
            return (BlockState)blockState.setValue((Property)((DirectionProperty)property), facingDirection);
        }
        return blockState;
    }

    private static BlockPos tryPlaceBlock(Level level, double x, double y, double z, Direction direction, Player player, BlockState blockState) {
        BlockPos pos = BlockPos.containing((double)x, (double)y, (double)z);
        if (!player.isShiftKeyDown() || direction == Direction.DOWN) {
            return null;
        }
        BlockPos targetPos = pos.relative(direction);
        BlockPos supportPos = targetPos.below();
        if (level.getBlockState(supportPos).isFaceSturdy((BlockGetter)level, supportPos, Direction.UP) && ShiftDownBlockPlaceProcedure.isReplaceable(level, level.getBlockState(targetPos))) {
            level.setBlock(targetPos, blockState, 3);
            return targetPos;
        }
        return null;
    }

    private static boolean isReplaceable(Level level, BlockState state) {
        BlockHitResult dummyHit = new BlockHitResult(Vec3.ZERO, Direction.DOWN, BlockPos.ZERO, false);
        return state.canBeReplaced() || state.canBeReplaced(new BlockPlaceContext(level, null, InteractionHand.MAIN_HAND, ItemStack.EMPTY, dummyHit)) || state.canBeReplaced(new BlockPlaceContext(level, null, InteractionHand.OFF_HAND, ItemStack.EMPTY, dummyHit));
    }
}

