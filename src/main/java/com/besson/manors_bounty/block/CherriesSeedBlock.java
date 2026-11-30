package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.grower.CherriesSeedTreeGrower;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class CherriesSeedBlock
extends SaplingBlock {
    public CherriesSeedBlock() {
        super((AbstractTreeGrower)new CherriesSeedTreeGrower(), BlockBehaviour.Properties.of().mapColor(MapColor.WARPED_WART_BLOCK).randomTicks().sound(SoundType.CHERRY_SAPLING).instabreak().noCollission().pushReaction(PushReaction.DESTROY));
    }

    public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
        return 100;
    }

    public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
        return 60;
    }
}

