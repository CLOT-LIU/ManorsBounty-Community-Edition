package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedPistachioTreeSaplingBlock
extends ItemPottedBlock {
    public PottedPistachioTreeSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.PISTACHIO_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.PISTACHIO.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_PISTACHIO_TREE_SAPLING.get());
    }
}

