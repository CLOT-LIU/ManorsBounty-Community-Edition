package com.besson.manors_bounty.block;

import com.besson.manors_bounty.StackableCropBlock;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.ItemsPlain;

public class CornCropBlock
extends StackableCropBlock {
    @Override
    protected IntegerProperty getAgeProperty() {
        return BlockStateProperties.AGE_2;
    }

    @Override
    protected ItemStack getSeedItem() {
        return new ItemStack((ItemLike)ItemsPlain.CORN_SEED.get());
    }

    @Override
    public int getMaxAge() {
        return 2;
    }

    @Override
    protected float getGrowthChance() {
        return 0.15f;
    }

    @Override
    protected VoxelShape getShapeForState(int age, boolean top) {
        if (age == 0 && top) {
            return Block.box((double)2.0, (double)0.0, (double)2.0, (double)14.0, (double)15.0, (double)14.0);
        }
        return Block.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
    }
}

