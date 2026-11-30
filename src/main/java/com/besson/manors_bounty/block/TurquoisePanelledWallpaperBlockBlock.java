package com.besson.manors_bounty.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class TurquoisePanelledWallpaperBlockBlock
extends Block {
    public TurquoisePanelledWallpaperBlockBlock() {
        super(BlockBehaviour.Properties.of().strength(2.0f, 6.0f));
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 15;
    }
}

