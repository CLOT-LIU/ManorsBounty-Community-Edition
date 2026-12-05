package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.procedures.ShiftDownPileVariableBlockPlaceProcedure;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart5;

public class EyeballJellyPlaceProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Direction direction, Entity entity, ItemStack itemstack) {
        if (direction == null || entity == null) {
            return InteractionResult.PASS;
        }
        return ShiftDownPileVariableBlockPlaceProcedure.execute(world, x, y, z, ((Block)BlocksPart5.EYEBALL_JELLY_BLOCK.get()).defaultBlockState(), direction, entity, itemstack, 3.0);
    }
}

