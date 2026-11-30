package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import com.besson.manors_bounty.procedures.ShiftDownVariableBlockPlaceProcedure;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;

public class BigPieSlicePlaceProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Direction direction, Entity entity, ItemStack itemstack) {
        if (direction == null || entity == null) {
            return InteractionResult.PASS;
        }
        if (itemstack.getItem() == ManorsBountyModItems.CHERRIES_PIE_SLICE.get()) {
            return ShiftDownVariableBlockPlaceProcedure.execute(world, x, y, z, ((Block)ManorsBountyModBlocks.CHERRIES_PIE.get()).defaultBlockState(), direction, entity, itemstack);
        }
        if (itemstack.getItem() == ManorsBountyModItems.TRUFFLE_PIE_SLICE.get()) {
            return ShiftDownVariableBlockPlaceProcedure.execute(world, x, y, z, ((Block)ManorsBountyModBlocks.TRUFFLE_PIE.get()).defaultBlockState(), direction, entity, itemstack);
        }
        return InteractionResult.PASS;
    }
}

