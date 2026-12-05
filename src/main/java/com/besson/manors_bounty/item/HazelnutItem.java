package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart6;

public class HazelnutItem
extends ItemNameBlockItem {
    public HazelnutItem() {
        super((Block)BlocksPart6.HAZELNUT_TREE_SAPLING.get(), new Item.Properties());
    }
}

