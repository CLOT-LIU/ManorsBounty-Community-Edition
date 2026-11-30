package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.server.level.ServerPlayer;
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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class StateBlockPlantProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState base_block, BlockState plant_blockstate, Direction direction, Entity entity, ItemStack itemstack) {
        BlockPos currentPos;
        if (direction == null || entity == null || base_block == null || plant_blockstate == null) {
            return InteractionResult.PASS;
        }
        if (world.isClientSide()) {
            return InteractionResult.PASS;
        }
        BlockPos targetPos = null;
        boolean isUpPlacement = false;
        boolean success = false;
        if (direction == Direction.UP) {
            BlockPos upperPos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
            currentPos = BlockPos.containing((double)x, (double)y, (double)z);
            if (StateBlockPlantProcedure.isReplaceable(world, world.getBlockState(upperPos)) && world.getBlockState(currentPos).getBlock() == base_block.getBlock()) {
                targetPos = upperPos;
                isUpPlacement = true;
                success = true;
            }
        }
        if (!success) {
            BlockPos currentPos2 = BlockPos.containing((double)x, (double)y, (double)z);
            BlockPos lowerPos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
            if (StateBlockPlantProcedure.isReplaceable(world, world.getBlockState(currentPos2)) && world.getBlockState(lowerPos).getBlock() == base_block.getBlock()) {
                targetPos = currentPos2;
                success = true;
            }
        }
        if (success && targetPos != null) {
            world.setBlock(targetPos, plant_blockstate, 3);
            if (world instanceof Level) {
                Level level = (Level)world;
                level.playSound(null, targetPos, plant_blockstate.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0f, 1.0f);
            }
            if (entity instanceof Player) {
                Player player = (Player)entity;
                if (!player.getAbilities().instabuild) {
                    itemstack.shrink(1);
                }
            }
            if (entity instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer)entity;
                serverPlayer.connection.send((Packet)new ClientboundBlockUpdatePacket((BlockGetter)world, targetPos));
                if (isUpPlacement) {
                    currentPos = BlockPos.containing((double)x, (double)y, (double)z);
                    serverPlayer.connection.send((Packet)new ClientboundBlockUpdatePacket((BlockGetter)world, currentPos));
                }
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    private static boolean isReplaceable(LevelAccessor world, BlockState blockState) {
        if (!(world instanceof Level)) {
            return blockState.canBeReplaced();
        }
        Level level = (Level)world;
        BlockHitResult dummyHit = new BlockHitResult(Vec3.ZERO, Direction.DOWN, BlockPos.ZERO, false);
        return blockState.canBeReplaced() || blockState.canBeReplaced(new BlockPlaceContext(level, null, InteractionHand.MAIN_HAND, ItemStack.EMPTY, dummyHit)) || blockState.canBeReplaced(new BlockPlaceContext(level, null, InteractionHand.OFF_HAND, ItemStack.EMPTY, dummyHit));
    }
}

