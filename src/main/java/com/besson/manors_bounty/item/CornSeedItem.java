package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;

public class CornSeedItem
extends ItemNameBlockItem {
    public CornSeedItem() {
        super((Block)ManorsBountyModBlocks.CORN_CROP.get(), new Item.Properties());
    }
}

