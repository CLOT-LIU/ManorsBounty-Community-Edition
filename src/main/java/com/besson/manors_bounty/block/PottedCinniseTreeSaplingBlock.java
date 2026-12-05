package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart6;

public class PottedCinniseTreeSaplingBlock
extends ItemPottedBlock {
    public PottedCinniseTreeSaplingBlock() {
        super(() -> (Block)BlocksPart6.CINNISE_TREE_SAPLING.get(), () -> (Item)ItemsPlain.STAR_ANISE.get());
        this.registerMapping(() -> (Block)BlocksPart6.POTTED_CINNISE_TREE_SAPLING.get());
    }
}

