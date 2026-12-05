package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart4;

public class TomatoSeedItem
extends ItemNameBlockItem {
    public TomatoSeedItem() {
        super((Block)BlocksPart4.TOMATO_CROP.get(), new Item.Properties());
    }
}

