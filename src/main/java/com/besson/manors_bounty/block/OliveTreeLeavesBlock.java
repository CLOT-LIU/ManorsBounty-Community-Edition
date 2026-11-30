package com.besson.manors_bounty.block;

import com.besson.manors_bounty.FruitLeavesBlock;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;

public class OliveTreeLeavesBlock
extends FruitLeavesBlock {
    public OliveTreeLeavesBlock() {
        super(MapColor.GRASS, SoundType.GRASS);
    }

    @Override
    protected ItemStack getDropFruit() {
        return new ItemStack((ItemLike)ManorsBountyModItems.OLIVE_FRUIT.get());
    }

    @Override
    protected ItemStack getRareDropFruit() {
        return new ItemStack((ItemLike)ManorsBountyModItems.BLACK_OLIVE_FRUIT.get());
    }

    @Override
    protected int getTickDropMin() {
        return 2;
    }

    @Override
    protected int getTickDropMax() {
        return 3;
    }

    @Override
    protected int getClickDropMin() {
        return 3;
    }

    @Override
    protected int getClickDropMax() {
        return 5;
    }
}

