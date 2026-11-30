package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedHollyTreeSaplingBlock
extends ItemPottedBlock {
    public PottedHollyTreeSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.HOLLY_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.HOLLY_BERRY.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_HOLLY_TREE_SAPLING.get());
    }
}

