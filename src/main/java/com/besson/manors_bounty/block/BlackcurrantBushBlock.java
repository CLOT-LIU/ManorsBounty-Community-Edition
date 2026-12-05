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

public class BlackcurrantBushBlock
extends BerryBushBlock {
    private static final VoxelShape[] SHAPES = new VoxelShape[]{Block.box((double)2.0, (double)0.0, (double)2.0, (double)14.0, (double)9.0, (double)14.0), Block.box((double)2.0, (double)0.0, (double)2.0, (double)14.0, (double)14.0, (double)14.0), Block.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0), Block.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0), Block.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0)};

    @Override
    protected VoxelShape[] getShapes() {
        return SHAPES;
    }

    @Override
    public ItemStack getDropItem() {
        return new ItemStack((ItemLike)ItemsPlain.BLACKCURRANT.get());
    }

    @Override
    public ItemStack getRareDropItem() {
        return new ItemStack((ItemLike)ItemsPlain.GOOSEBERRY.get());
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
        return state.is(Blocks.END_STONE);
    }
}

