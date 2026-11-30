package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedAlmondTreeSaplingBlock
extends ItemPottedBlock {
    public PottedAlmondTreeSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.ALMOND_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.ALMOND.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_ALMOND_TREE_SAPLING.get());
    }
}

