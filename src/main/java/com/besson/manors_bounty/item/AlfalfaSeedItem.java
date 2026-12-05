package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart1;

public class AlfalfaSeedItem
extends ItemNameBlockItem {
    public AlfalfaSeedItem() {
        super((Block)BlocksPart1.ALFALFA_CROP.get(), new Item.Properties());
    }
}

