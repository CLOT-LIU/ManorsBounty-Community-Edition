package com.besson.manors_bounty.block;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import com.besson.manors_bounty.init.BlocksPart4;

public class PottedCoconutSproutBlock
extends FlowerPotBlock {
    public PottedCoconutSproutBlock() {
        super(() -> (FlowerPotBlock)Blocks.FLOWER_POT, () -> (Block)BlocksPart4.COCONUT_SPROUT.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false));
        ((FlowerPotBlock)Blocks.FLOWER_POT).addPlant(ResourceLocation.parse("manors_bounty:coconut_sprout"), () -> this);
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }
}

