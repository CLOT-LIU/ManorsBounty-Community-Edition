package com.besson.manors_bounty.block;

import com.besson.manors_bounty.BerryBushBlock;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.ItemsPlain;

public class RaspberryBushBlock
extends BerryBushBlock {
    private static final VoxelShape[] SHAPES = new VoxelShape[]{Block.box((double)3.0, (double)0.0, (double)3.0, (double)13.0, (double)10.0, (double)13.0), Block.box((double)2.0, (double)0.0, (double)2.0, (double)14.0, (double)13.0, (double)14.0), Block.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0), Block.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0), Block.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0)};

    @Override
    protected VoxelShape[] getShapes() {
        return SHAPES;
    }

    @Override
    public ItemStack getDropItem() {
        return new ItemStack((ItemLike)ItemsPlain.RASPBERRY.get());
    }

    @Override
    public ItemStack getRareDropItem() {
        return new ItemStack((ItemLike)ItemsPlain.BLACKBERRY.get());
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
}

