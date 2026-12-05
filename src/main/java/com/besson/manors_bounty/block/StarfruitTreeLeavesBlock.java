package com.besson.manors_bounty.block;

import com.besson.manors_bounty.FruitLeavesBlock;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import com.besson.manors_bounty.init.ItemsPlain;

public class StarfruitTreeLeavesBlock
extends FruitLeavesBlock {
    public StarfruitTreeLeavesBlock() {
        super(MapColor.TERRACOTTA_LIGHT_GREEN, SoundType.GRASS);
    }

    @Override
    protected ItemStack getDropFruit() {
        return new ItemStack((ItemLike)ItemsPlain.STARFRUIT.get());
    }

    @Override
    protected int getTickDropMin() {
        return 1;
    }

    @Override
    protected int getTickDropMax() {
        return 1;
    }

    @Override
    protected int getClickDropMin() {
        return 1;
    }

    @Override
    protected int getClickDropMax() {
        return 2;
    }
}

