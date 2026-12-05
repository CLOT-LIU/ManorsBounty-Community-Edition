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
import com.besson.manors_bounty.init.BlocksPart2;

public class PottedDragonFruitCactusFlowerBlock
extends FlowerPotBlock {
    public PottedDragonFruitCactusFlowerBlock() {
        super(() -> (FlowerPotBlock)Blocks.FLOWER_POT, () -> (Block)BlocksPart2.DRAGON_FRUIT_CACTUS_FLOWER.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false));
        ((FlowerPotBlock)Blocks.FLOWER_POT).addPlant(ResourceLocation.parse("manors_bounty:dragon_fruit_cactus_flower"), () -> this);
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }
}

