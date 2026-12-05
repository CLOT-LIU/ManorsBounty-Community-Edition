package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart6;

public class HamimelonSeedItem
extends ItemNameBlockItem {
    public HamimelonSeedItem() {
        super((Block)BlocksPart6.HAMIMELON_STEM.get(), new Item.Properties());
    }
}

