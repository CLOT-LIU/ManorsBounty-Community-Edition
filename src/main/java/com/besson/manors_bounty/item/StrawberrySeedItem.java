package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;

public class StrawberrySeedItem
extends ItemNameBlockItem {
    public StrawberrySeedItem() {
        super((Block)ManorsBountyModBlocks.STRAWBERRY_BUSH.get(), new Item.Properties());
    }
}

