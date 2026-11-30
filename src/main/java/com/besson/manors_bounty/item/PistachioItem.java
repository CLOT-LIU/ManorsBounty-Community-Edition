package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;

public class PistachioItem
extends ItemNameBlockItem {
    public PistachioItem() {
        super((Block)ManorsBountyModBlocks.PISTACHIO_TREE_SAPLING.get(), new Item.Properties());
    }
}

