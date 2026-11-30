package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedHazelnutTreeSaplingBlock
extends ItemPottedBlock {
    public PottedHazelnutTreeSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.HAZELNUT_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.HAZELNUT.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_HAZELNUT_TREE_SAPLING.get());
    }
}

