package com.besson.manors_bounty.block;

import com.besson.manors_bounty.FruitLeavesBlock;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import com.besson.manors_bounty.init.ItemsPlain;

public class KiwifruitTreeLeavesBlock
extends FruitLeavesBlock {
    public KiwifruitTreeLeavesBlock() {
        super(MapColor.EMERALD, SoundType.GRASS);
    }

    @Override
    protected ItemStack getDropFruit() {
        return new ItemStack((ItemLike)ItemsPlain.KIWIFRUIT.get());
    }

    @Override
    protected ItemStack getRareDropFruit() {
        return new ItemStack((ItemLike)ItemsPlain.GOLD_KIWIFRUIT.get());
    }

    @Override
    protected int getTickDropMin() {
        return 1;
    }

    @Override
    protected int getTickDropMax() {
        return 2;
    }

    @Override
    protected int getClickDropMin() {
        return 2;
    }

    @Override
    protected int getClickDropMax() {
        return 3;
    }
}

