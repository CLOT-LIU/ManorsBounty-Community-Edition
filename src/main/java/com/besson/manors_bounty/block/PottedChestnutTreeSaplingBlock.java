package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart6;

public class PottedChestnutTreeSaplingBlock
extends ItemPottedBlock {
    public PottedChestnutTreeSaplingBlock() {
        super(() -> (Block)BlocksPart6.CHESTNUT_TREE_SAPLING.get(), () -> (Item)ItemsPlain.CHESTNUT.get());
        this.registerMapping(() -> (Block)BlocksPart6.POTTED_CHESTNUT_TREE_SAPLING.get());
    }
}

