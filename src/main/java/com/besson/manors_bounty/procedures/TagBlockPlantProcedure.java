package com.besson.manors_bounty.procedures;

import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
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

public class TagBlockPlantProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState plant_blockstate, Direction direction, Entity entity, ItemStack itemstack, String tag_name) {
        if (direction == null || entity == null || tag_name == null) {
            return InteractionResult.PASS;
        }
        if (world.isClientSide()) {
            return InteractionResult.PASS;
        }
        BlockPos targetPos = null;
        boolean isUpPlacement = false;
        if (direction == Direction.UP && TagBlockPlantProcedure.isReplaceable(world, world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z))) && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse(tag_name.toLowerCase(Locale.ENGLISH))))) {
            targetPos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
            isUpPlacement = true;
        } else if (TagBlockPlantProcedure.isReplaceable(world, world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z))) && world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse(tag_name.toLowerCase(Locale.ENGLISH))))) {
            targetPos = BlockPos.containing((double)x, (double)y, (double)z);
        }
        if (targetPos != null) {
            world.setBlock(targetPos, plant_blockstate, 3);
            if (world instanceof Level) {
                Level _level = (Level)world;
                _level.playSound(null, targetPos, plant_blockstate.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0f, 1.0f);
            }
            if (entity instanceof Player) {
                Player player = (Player)entity;
                if (!player.getAbilities().instabuild) {
                    itemstack.shrink(1);
                }
            }
            if (!world.isClientSide() && entity instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer)entity;
                serverPlayer.connection.send((Packet)new ClientboundBlockUpdatePacket((BlockGetter)world, targetPos));
                if (isUpPlacement) {
                    serverPlayer.connection.send((Packet)new ClientboundBlockUpdatePacket((BlockGetter)world, BlockPos.containing((double)x, (double)y, (double)z)));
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

