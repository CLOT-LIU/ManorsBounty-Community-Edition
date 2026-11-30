package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedChestnutTreeSaplingBlock
extends ItemPottedBlock {
    public PottedChestnutTreeSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.CHESTNUT_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.CHESTNUT.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_CHESTNUT_TREE_SAPLING.get());
    }
}

