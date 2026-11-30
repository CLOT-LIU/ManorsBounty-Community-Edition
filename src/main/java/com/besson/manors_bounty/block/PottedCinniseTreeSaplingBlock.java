package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedCinniseTreeSaplingBlock
extends ItemPottedBlock {
    public PottedCinniseTreeSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.CINNISE_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.STAR_ANISE.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_CINNISE_TREE_SAPLING.get());
    }
}

