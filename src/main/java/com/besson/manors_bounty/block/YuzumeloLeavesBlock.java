package com.besson.manors_bounty.block;

import com.besson.manors_bounty.HangingFruitLeavesBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import com.besson.manors_bounty.init.BlocksPart3;

public class YuzumeloLeavesBlock
extends HangingFruitLeavesBlock {
    public YuzumeloLeavesBlock() {
        super(MapColor.COLOR_GREEN, SoundType.GRASS);
    }

    @Override
    protected BlockState getFruitBlock() {
        return ((Block)BlocksPart3.YUZUMELO_FRUIT.get()).defaultBlockState();
    }

    @Override
    protected ItemStack getRareDropItem() {
        return new ItemStack((ItemLike)BlocksPart3.YUZUMELO.get());
    }
}

