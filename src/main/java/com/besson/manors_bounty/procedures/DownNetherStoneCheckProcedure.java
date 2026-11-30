package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelAccessor;

public class DownNetherStoneCheckProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:pimento_plantable_blocks")));
    }
}

