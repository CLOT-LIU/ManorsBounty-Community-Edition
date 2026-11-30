package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;

public class JalapenoSeedItem
extends ItemNameBlockItem {
    public JalapenoSeedItem() {
        super((Block)ManorsBountyModBlocks.JALAPENO_CROP.get(), new Item.Properties());
    }
}

