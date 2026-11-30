package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedCashewTreeSaplingBlock
extends ItemPottedBlock {
    public PottedCashewTreeSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.CASHEW_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.CASHEW.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_CASHEW_TREE_SAPLING.get());
    }
}

