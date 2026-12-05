package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.procedures.VineCropPlantProcedure;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import com.besson.manors_bounty.init.BlocksPart4;

public class PassionFruitSlicePlantProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Direction direction, Entity entity, ItemStack itemstack) {
        if (direction == null || entity == null) {
            return InteractionResult.PASS;
        }
        return VineCropPlantProcedure.execute(world, x, y, z, blockstate, ((Block)BlocksPart4.WILD_PASSION_FRUIT_VINE.get()).defaultBlockState(), direction, entity, itemstack, 3.0);
    }
}

