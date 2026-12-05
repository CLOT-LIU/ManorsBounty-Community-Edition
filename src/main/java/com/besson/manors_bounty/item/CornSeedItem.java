package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart5;

public class CornSeedItem
extends ItemNameBlockItem {
    public CornSeedItem() {
        super((Block)BlocksPart5.CORN_CROP.get(), new Item.Properties());
    }
}

