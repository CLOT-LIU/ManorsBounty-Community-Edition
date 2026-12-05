package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart6;

public class PottedAlmondTreeSaplingBlock
extends ItemPottedBlock {
    public PottedAlmondTreeSaplingBlock() {
        super(() -> (Block)BlocksPart6.ALMOND_TREE_SAPLING.get(), () -> (Item)ItemsPlain.ALMOND.get());
        this.registerMapping(() -> (Block)BlocksPart6.POTTED_ALMOND_TREE_SAPLING.get());
    }
}

