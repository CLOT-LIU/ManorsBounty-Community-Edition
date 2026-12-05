package com.besson.manors_bounty.block;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import com.besson.manors_bounty.init.BlocksPart2;

public class DragonFruitCactusBlock
extends CactusBlock {
    public DragonFruitCactusBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.WOOL).strength(0.4f).noOcclusion().randomTicks().isRedstoneConductor((bs, br, bp) -> false));
    }

    public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        super.randomTick(state, world, pos, random);
        BlockPos above = pos.above();
        int height = 1;
        while (world.getBlockState(pos.below(height)).is((Block)this)) {
            ++height;
        }
        if (height >= 3 && world.isEmptyBlock(above)) {
            int age = (Integer)state.getValue((Property)AGE);
            if (age >= 15) {
                world.setBlock(above, ((Block)BlocksPart2.DRAGON_FRUIT_CACTUS_FLOWER.get()).defaultBlockState(), 3);
                world.setBlock(pos, (BlockState)state.setValue((Property)AGE, Integer.valueOf(0)), 4);
            } else if (height >= 3) {
                world.setBlock(pos, (BlockState)state.setValue((Property)AGE, Integer.valueOf(age + 1)), 4);
            }
        }
    }

    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockState neighbor = world.getBlockState(pos.relative(direction));
            if (!neighbor.isSolidRender((BlockGetter)world, pos.relative(direction)) && !world.getFluidState(pos.relative(direction)).is(FluidTags.LAVA)) continue;
            return false;
        }
        BlockState below = world.getBlockState(pos.below());
        return (below.is((Block)this) || below.is(BlockTags.SAND)) && !world.getBlockState(pos.above()).liquid();
    }

    public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
        return 0;
    }
}

