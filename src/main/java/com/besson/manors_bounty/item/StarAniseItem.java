package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart6;

public class StarAniseItem
extends ItemNameBlockItem {
    public StarAniseItem() {
        super((Block)BlocksPart6.CINNISE_TREE_SAPLING.get(), new Item.Properties());
    }
}

