package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart5;
import com.besson.manors_bounty.init.BlocksPart6;

public class PottedAlpineTreeSaplingBlock
extends ItemPottedBlock {
    public PottedAlpineTreeSaplingBlock() {
        super(() -> (Block)BlocksPart5.ALPINE_TREE_SAPLING.get(), () -> (Item)ItemsPlain.JUNIPER_BERRY.get());
        this.registerMapping(() -> (Block)BlocksPart6.POTTED_ALPINE_TREE_SAPLING.get());
    }
}

