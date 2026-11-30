package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BonemealableBlock;

public class RichBlackDirtFarmlandRandomTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() instanceof BonemealableBlock && Math.random() < 0.25) {
            BlockPos _bp;
            Level _level;
            if (world instanceof Level && (BoneMealItem.growCrop((ItemStack)new ItemStack((ItemLike)Items.BONE_MEAL), (Level)(_level = (Level)world), (BlockPos)(_bp = BlockPos.containing((double)x, (double)(y + 1.0), (double)z))) || BoneMealItem.growWaterPlant((ItemStack)new ItemStack((ItemLike)Items.BONE_MEAL), (Level)_level, (BlockPos)_bp, null)) && !_level.isClientSide()) {
                _level.levelEvent(2005, _bp, 0);
            }
            if (Math.random() < 0.05 && world instanceof Level && (BoneMealItem.growCrop((ItemStack)new ItemStack((ItemLike)Items.BONE_MEAL), (Level)(_level = (Level)world), (BlockPos)(_bp = BlockPos.containing((double)x, (double)(y + 1.0), (double)z))) || BoneMealItem.growWaterPlant((ItemStack)new ItemStack((ItemLike)Items.BONE_MEAL), (Level)_level, (BlockPos)_bp, null)) && !_level.isClientSide()) {
                _level.levelEvent(2005, _bp, 0);
            }
        }
    }
}

