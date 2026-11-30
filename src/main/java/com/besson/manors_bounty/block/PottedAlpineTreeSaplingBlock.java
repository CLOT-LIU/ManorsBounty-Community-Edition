package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedAlpineTreeSaplingBlock
extends ItemPottedBlock {
    public PottedAlpineTreeSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.ALPINE_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.JUNIPER_BERRY.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_ALPINE_TREE_SAPLING.get());
    }
}

