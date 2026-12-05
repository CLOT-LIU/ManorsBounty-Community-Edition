package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart5;

public class PeanutItem
extends ItemNameBlockItem {
    public PeanutItem() {
        super((Block)BlocksPart5.PEANUT_CROP.get(), new Item.Properties());
    }
}

