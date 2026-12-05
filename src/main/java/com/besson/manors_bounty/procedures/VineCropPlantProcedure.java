package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.fml.common.Mod;
import com.besson.manors_bounty.init.BlocksPart3;

@Mod.EventBusSubscriber
public class VineCropPlantProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, BlockState wild_vine_block, Direction direction, Entity entity, ItemStack itemstack, double stack_state) {
        if (world.isClientSide()) {
            return InteractionResult.PASS;
        }
        if (direction == null || entity == null) {
            return InteractionResult.PASS;
        }
        boolean placed = false;
        BlockPos soundPos = null;

        // Try placing on vine stake above (if vine stake above, dirt here, direction UP, and stake state is 0)
        if (world.getBlockState(BlockPos.containing(x, y + 1.0, z)).getBlock() == BlocksPart3.VINE_STAKE.get()
                && world.getBlockState(BlockPos.containing(x, y, z)).is(BlockTags.create(ResourceLocation.parse("minecraft:dirt")))
                && direction == Direction.UP) {
            Property<?> prop = world.getBlockState(BlockPos.containing(x, y + 1.0, z)).getBlock().getStateDefinition().getProperty("blockstate");
            int v0 = -1;
            if (prop instanceof IntegerProperty) {
                v0 = world.getBlockState(BlockPos.containing(x, y + 1.0, z)).getValue((IntegerProperty) prop);
            }
            if (v0 == 0) {
                int value = (int) stack_state;
                BlockPos pos = BlockPos.containing(x, y + 1.0, z);
                BlockState bs = world.getBlockState(pos);
                Property<?> prop2 = bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (prop2 instanceof IntegerProperty && ((IntegerProperty) prop2).getPossibleValues().contains(value)) {
                    world.setBlock(pos, bs.setValue((IntegerProperty) prop2, value), 3);
                    placed = true;
                    soundPos = pos;
                }
            }
        }
        // Try placing on current position (if current is vine stake and below is dirt)
        if (!placed) {
            if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() == BlocksPart3.VINE_STAKE.get()
                    && world.getBlockState(BlockPos.containing(x, y - 1.0, z)).is(BlockTags.create(ResourceLocation.parse("minecraft:dirt")))) {
                Property<?> prop = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                int v1 = -1;
                if (prop instanceof IntegerProperty) {
                    v1 = blockstate.getValue((IntegerProperty) prop);
                }
                if (v1 == 0) {
                    int value = (int) stack_state;
                    BlockPos pos = BlockPos.containing(x, y, z);
                    BlockState bs = world.getBlockState(pos);
                    Property<?> prop2 = bs.getBlock().getStateDefinition().getProperty("blockstate");
                    if (prop2 instanceof IntegerProperty && ((IntegerProperty) prop2).getPossibleValues().contains(value)) {
                        world.setBlock(pos, bs.setValue((IntegerProperty) prop2, value), 3);
                        placed = true;
                        soundPos = pos;
                    }
                } else if (direction == Direction.DOWN
                        && !world.getBlockState(BlockPos.containing(x, y, z)).canBeReplaced()
                        && world.getBlockState(BlockPos.containing(x, y - 1.0, z)).canBeReplaced()) {
                    world.setBlock(BlockPos.containing(x, y - 1.0, z), wild_vine_block, 3);
                    placed = true;
                    soundPos = BlockPos.containing(x, y - 1.0, z);
                }
            }
        }

        if (placed && soundPos != null) {
            if (entity instanceof Player player) {
                if (!player.getAbilities().instabuild) {
                    itemstack.shrink(1);
                }
            }
            if (world instanceof Level level) {
                level.playSound(null, soundPos, wild_vine_block.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0f, 1.0f);
                level.sendBlockUpdated(soundPos, world.getBlockState(soundPos), world.getBlockState(soundPos), 3);
                if (entity instanceof ServerPlayer serverPlayer) {
                    serverPlayer.connection.send(new ClientboundBlockUpdatePacket(level, soundPos));
                }
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}

