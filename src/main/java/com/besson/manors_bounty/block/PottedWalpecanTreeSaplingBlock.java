package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedWalpecanTreeSaplingBlock
extends ItemPottedBlock {
    public PottedWalpecanTreeSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.WALPECAN_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.WALPECAN.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_WALPECAN_TREE_SAPLING.get());
    }
}

