package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart4;
import com.besson.manors_bounty.init.BlocksPart6;

public class PottedPurpleSugarCaneBlock
extends ItemPottedBlock {
    public PottedPurpleSugarCaneBlock() {
        super(() -> (Block)BlocksPart4.PURPLE_SUGAR_CANE_BLOCK.get(), () -> (Item)ItemsPlain.PURPLE_SUGAR_CANE.get());
        this.registerMapping(() -> (Block)BlocksPart6.POTTED_PURPLE_SUGAR_CANE.get());
    }
}

