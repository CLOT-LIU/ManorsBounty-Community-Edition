package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedMyriclaveTreeSaplingBlock
extends ItemPottedBlock {
    public PottedMyriclaveTreeSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.MYRICLAVE_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.NUTMEG.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_MYRICLAVE_TREE_SAPLING.get());
    }
}

