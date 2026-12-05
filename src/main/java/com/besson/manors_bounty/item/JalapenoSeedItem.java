package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart4;

public class JalapenoSeedItem
extends ItemNameBlockItem {
    public JalapenoSeedItem() {
        super((Block)BlocksPart4.JALAPENO_CROP.get(), new Item.Properties());
    }
}

