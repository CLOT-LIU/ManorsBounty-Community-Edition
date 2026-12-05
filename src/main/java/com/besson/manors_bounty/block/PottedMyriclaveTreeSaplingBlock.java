package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart6;

public class PottedMyriclaveTreeSaplingBlock
extends ItemPottedBlock {
    public PottedMyriclaveTreeSaplingBlock() {
        super(() -> (Block)BlocksPart6.MYRICLAVE_TREE_SAPLING.get(), () -> (Item)ItemsPlain.NUTMEG.get());
        this.registerMapping(() -> (Block)BlocksPart6.POTTED_MYRICLAVE_TREE_SAPLING.get());
    }
}

