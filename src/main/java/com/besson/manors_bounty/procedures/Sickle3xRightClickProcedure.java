package com.besson.manors_bounty.procedures;

import java.util.List;
import com.besson.manors_bounty.BerryBushBlock;
import com.besson.manors_bounty.DoubleCropBlock;
import com.besson.manors_bounty.HangingFruitBlock;
import com.besson.manors_bounty.StackableCropBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraftforge.registries.ForgeRegistries;

public class Sickle3xRightClickProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Player player) {
        Block block = blockstate.getBlock();
        BlockPos clickedPos = BlockPos.containing((double)x, (double)y, (double)z);
        if (blockstate.is(BlockTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:not_harvestable")))) {
            return InteractionResult.PASS;
        }
        if (blockstate.is(BlockTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:sickle_destroy")))) {
            return Sickle3xRightClickProcedure.handleSickleDestroy(world, clickedPos, block, player);
        }
        if (block instanceof HangingFruitBlock || block instanceof StackableCropBlock) {
            return Sickle3xRightClickProcedure.handleSickleDestroy(world, clickedPos, block, player);
        }
        if (block instanceof DoubleCropBlock) {
            DoubleCropBlock crop = (DoubleCropBlock)block;
            return Sickle3xRightClickProcedure.handleDoubleCrop(world, clickedPos, blockstate, crop, player);
        }
        if (block instanceof BerryBushBlock) {
            BerryBushBlock bush = (BerryBushBlock)block;
            return Sickle3xRightClickProcedure.handleBerryBush(world, clickedPos, blockstate, bush, player);
        }
        IntegerProperty ageProperty = Sickle3xRightClickProcedure.getAgeProperty(blockstate);
        if (ageProperty != null && (Integer)blockstate.getValue((Property)ageProperty) == Sickle3xRightClickProcedure.getMaxAge(blockstate)) {
            return Sickle3xRightClickProcedure.handleGenericCrop(world, clickedPos, block, player);
        }
        return InteractionResult.PASS;
    }

    private static InteractionResult handleBerryBush(LevelAccessor world, BlockPos clickedPos, BlockState blockstate, BerryBushBlock bush, Player player) {
        int age = (Integer)blockstate.getValue((Property)BerryBushBlock.AGE);
        if (age < bush.getMaxAge()) {
            return InteractionResult.PASS;
        }
        BerryBushBlock block = bush;
        float playerYaw = player.getYRot();
        BlockPos offset = Sickle3xRightClickProcedure.getTargetOffset(playerYaw);
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dz = -1; dz <= 1; ++dz) {
                BerryBushBlock checkBush;
                int checkAge;
                BlockPos checkPos = clickedPos.offset(offset.getX() + dx, 0, offset.getZ() + dz);
                BlockState checkState = world.getBlockState(checkPos);
                if (checkState.getBlock() != block || (checkAge = ((Integer)checkState.getValue((Property)BerryBushBlock.AGE)).intValue()) != (checkBush = (BerryBushBlock)checkState.getBlock()).getMaxAge()) continue;
                ItemStack dropItem = (Boolean)checkState.getValue((Property)BerryBushBlock.RARE) != false ? checkBush.getRareDropItem() : checkBush.getDropItem();
                int count = Mth.nextInt((RandomSource)world.getRandom(), (int)checkBush.getDropMin(), (int)checkBush.getDropMax());
                world.setBlock(checkPos, (BlockState)((BlockState)((BlockState)checkState.setValue((Property)BerryBushBlock.AGE, Integer.valueOf(checkBush.getHarvestResetAge()))).setValue((Property)BerryBushBlock.TRIMMED, Boolean.valueOf(false))).setValue((Property)BerryBushBlock.RARE, Boolean.valueOf(false)), 2);
                Sickle3xRightClickProcedure.spawnDrop(world, clickedPos, new ItemStack((ItemLike)dropItem.getItem(), count));
                Sickle3xRightClickProcedure.playSound(world, checkPos);
                Sickle3xRightClickProcedure.damageTool(player);
            }
        }
        return InteractionResult.SUCCESS;
    }

    private static InteractionResult handleDoubleCrop(LevelAccessor world, BlockPos clickedPos, BlockState blockstate, DoubleCropBlock crop, Player player) {
        BlockState lowerState;
        BlockPos lowerClickedPos = clickedPos;
        if (blockstate.hasProperty((Property)DoubleCropBlock.HALF) && blockstate.getValue((Property)DoubleCropBlock.HALF) == DoubleBlockHalf.UPPER) {
            lowerClickedPos = clickedPos.below();
        }
        if (!((lowerState = world.getBlockState(lowerClickedPos)).getBlock() instanceof DoubleCropBlock)) {
            return InteractionResult.PASS;
        }
        if ((Integer)lowerState.getValue((Property)DoubleCropBlock.AGE) < crop.getMaxAge()) {
            return InteractionResult.PASS;
        }
        DoubleCropBlock block = crop;
        float playerYaw = player.getYRot();
        BlockPos offset = Sickle3xRightClickProcedure.getTargetOffset(playerYaw);
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dz = -1; dz <= 1; ++dz) {
                BlockPos checkLowerPos = lowerClickedPos.offset(offset.getX() + dx, 0, offset.getZ() + dz);
                BlockState checkLowerState = world.getBlockState(checkLowerPos);
                if (checkLowerState.getBlock() != block || !checkLowerState.hasProperty((Property)DoubleCropBlock.HALF) || checkLowerState.getValue((Property)DoubleCropBlock.HALF) != DoubleBlockHalf.LOWER || (Integer)checkLowerState.getValue((Property)DoubleCropBlock.AGE) < crop.getMaxAge()) continue;
                int harvestAge = crop.getHarvestAge();
                BlockPos checkUpperPos = checkLowerPos.above();
                BlockState checkUpperState = world.getBlockState(checkUpperPos);
                if (world instanceof ServerLevel) {
                    ServerLevel serverLevel = (ServerLevel)world;
                    List<ItemStack> drops = checkLowerState.getDrops(new LootParams.Builder(serverLevel).withParameter(LootContextParams.ORIGIN, checkLowerPos.getCenter()).withParameter(LootContextParams.BLOCK_STATE, checkLowerState).withParameter(LootContextParams.TOOL, ItemStack.EMPTY));
                    for (ItemStack drop : drops) {
                        Sickle3xRightClickProcedure.spawnDrop(world, clickedPos, drop);
                    }
                }
                world.setBlock(checkLowerPos, (BlockState)checkLowerState.setValue((Property)DoubleCropBlock.AGE, Integer.valueOf(harvestAge)), 2);
                if (checkUpperState.getBlock() == block) {
                    world.setBlock(checkUpperPos, (BlockState)checkUpperState.setValue((Property)DoubleCropBlock.AGE, Integer.valueOf(harvestAge)), 3);
                }
                Sickle3xRightClickProcedure.playSound(world, checkLowerPos);
                Sickle3xRightClickProcedure.damageTool(player);
            }
        }
        return InteractionResult.SUCCESS;
    }

    private static InteractionResult handleSickleDestroy(LevelAccessor world, BlockPos clickedPos, Block block, Player player) {
        float playerYaw = player.getYRot();
        BlockPos offset = Sickle3xRightClickProcedure.getTargetOffset(playerYaw);
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dz = -1; dz <= 1; ++dz) {
                BlockPos checkPos = clickedPos.offset(offset.getX() + dx, 0, offset.getZ() + dz);
                BlockState checkState = world.getBlockState(checkPos);
                if (checkState.getBlock() != block) continue;
                if (world instanceof ServerLevel) {
                    ServerLevel serverLevel = (ServerLevel)world;
                    List<ItemStack> drops = Block.getDrops((BlockState)checkState, (ServerLevel)serverLevel, (BlockPos)checkPos, null);
                    for (ItemStack drop : drops) {
                        Sickle3xRightClickProcedure.spawnDrop(world, clickedPos, drop);
                    }
                    serverLevel.removeBlock(checkPos, false);
                }
                Sickle3xRightClickProcedure.playSound(world, checkPos);
                Sickle3xRightClickProcedure.damageTool(player);
            }
        }
        return InteractionResult.SUCCESS;
    }

    private static InteractionResult handleGenericCrop(LevelAccessor world, BlockPos clickedPos, Block block, Player player) {
        float playerYaw = player.getYRot();
        BlockPos offset = Sickle3xRightClickProcedure.getTargetOffset(playerYaw);
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dz = -1; dz <= 1; ++dz) {
                IntegerProperty checkAge;
                BlockPos checkPos = clickedPos.offset(offset.getX() + dx, 0, offset.getZ() + dz);
                BlockState checkState = world.getBlockState(checkPos);
                if (checkState.getBlock() != block || (checkAge = Sickle3xRightClickProcedure.getAgeProperty(checkState)) == null || (Integer)checkState.getValue((Property)checkAge) != Sickle3xRightClickProcedure.getMaxAge(checkState)) continue;
                Sickle3xRightClickProcedure.dropItem(world, clickedPos, block, checkState, checkPos);
                Sickle3xRightClickProcedure.resetBlockState(world, checkPos, checkState);
                Sickle3xRightClickProcedure.playSound(world, checkPos);
                Sickle3xRightClickProcedure.damageTool(player);
            }
        }
        return InteractionResult.SUCCESS;
    }

    private static IntegerProperty getAgeProperty(BlockState state) {
        IntegerProperty ip;
        Property property = state.getBlock().getStateDefinition().getProperty("age");
        return property instanceof IntegerProperty ? (ip = (IntegerProperty)property) : null;
    }

    private static int getMaxAge(BlockState state) {
        IntegerProperty ageProperty = Sickle3xRightClickProcedure.getAgeProperty(state);
        if (ageProperty != null) {
            return ageProperty.getPossibleValues().stream().max(Integer::compareTo).orElse(0);
        }
        return 0;
    }

    private static BlockPos getTargetOffset(float yaw) {
        int xOffset = 0;
        int zOffset = 0;
        if (yaw >= -45.0f && yaw < 45.0f) {
            zOffset = 1;
        } else if (yaw >= 45.0f && yaw < 135.0f) {
            xOffset = -1;
        } else if (yaw >= 135.0f || yaw < -135.0f) {
            zOffset = -1;
        } else if (yaw >= -135.0f && yaw < -45.0f) {
            xOffset = 1;
        }
        return new BlockPos(xOffset, 0, zOffset);
    }

    private static void resetBlockState(LevelAccessor world, BlockPos pos, BlockState blockstate) {
        IntegerProperty ageProperty = Sickle3xRightClickProcedure.getAgeProperty(blockstate);
        if (ageProperty != null) {
            world.setBlock(pos, (BlockState)blockstate.setValue((Property)ageProperty, Integer.valueOf(0)), 3);
        }
    }

    private static void spawnDrop(LevelAccessor world, BlockPos clickedPos, ItemStack stack) {
        if (world instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)world;
            if (!stack.isEmpty()) {
                ItemEntity entity = new ItemEntity((Level)serverLevel, (double)clickedPos.getX() + 0.5, (double)clickedPos.getY() + 0.5, (double)clickedPos.getZ() + 0.5, stack);
                entity.setPickUpDelay(10);
                serverLevel.addFreshEntity(entity);
            }
        }
    }

    private static void dropItem(LevelAccessor world, BlockPos clickedPos, Block block, BlockState blockstate, BlockPos sourcePos) {
        if (world instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)world;
            List<ItemStack> drops = Block.getDrops((BlockState)blockstate, (ServerLevel)serverLevel, (BlockPos)sourcePos, null);
            for (ItemStack stack : drops) {
                Sickle3xRightClickProcedure.spawnDrop(world, clickedPos, stack);
            }
        }
    }

    private static void playSound(LevelAccessor world, BlockPos pos) {
        if (world instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)world;
            serverLevel.playSound(null, pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.beehive.shear")), SoundSource.BLOCKS, 1.0f, 1.0f);
        }
    }

    private static void damageTool(Player player) {
        ItemStack tool;
        if (!player.isCreative() && (tool = player.getMainHandItem()).isDamageableItem()) {
            tool.hurtAndBreak(1, (LivingEntity)player, p -> p.broadcastBreakEvent(p.getUsedItemHand()));
        }
    }
}

