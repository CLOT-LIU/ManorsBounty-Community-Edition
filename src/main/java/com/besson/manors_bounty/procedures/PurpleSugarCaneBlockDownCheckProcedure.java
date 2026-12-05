package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelAccessor;
import com.besson.manors_bounty.init.BlocksPart4;

public class PurpleSugarCaneBlockDownCheckProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("minecraft:dirt"))) || world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock() == BlocksPart4.PURPLE_SUGAR_CANE_BLOCK.get();
    }
}

