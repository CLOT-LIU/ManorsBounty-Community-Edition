package com.besson.manors_bounty.block;

import com.besson.manors_bounty.BerryBushBlock;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.ItemsPlain;

public class StrawberryBushBlock
extends BerryBushBlock {
    private static final VoxelShape[] SHAPES = new VoxelShape[]{Block.box((double)4.0, (double)0.0, (double)4.0, (double)12.0, (double)3.5, (double)12.0), Block.box((double)3.0, (double)0.0, (double)3.0, (double)13.0, (double)4.0, (double)13.0), Block.box((double)2.0, (double)0.0, (double)2.0, (double)14.0, (double)4.0, (double)14.0), Block.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)5.5, (double)16.0), Block.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)5.5, (double)16.0)};

    @Override
    protected VoxelShape[] getShapes() {
        return SHAPES;
    }

    @Override
    public ItemStack getDropItem() {
        return new ItemStack((ItemLike)ItemsPlain.STRAWBERRY.get());
    }

    @Override
    protected ItemStack getSeedItem() {
        return new ItemStack((ItemLike)ItemsPlain.STRAWBERRY_SEED.get());
    }

    @Override
    public ItemStack getRareDropItem() {
        return new ItemStack((ItemLike)ItemsPlain.PINEBERRY.get());
    }

    @Override
    public int getMaxAge() {
        return 4;
    }

    @Override
    public int getHarvestResetAge() {
        return 2;
    }

    @Override
    public int getDropMin() {
        return 2;
    }

    @Override
    public int getDropMax() {
        return 3;
    }

    @Override
    protected float getGrowthChance() {
        return 0.2f;
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return state.is(Blocks.FARMLAND);
    }
}

