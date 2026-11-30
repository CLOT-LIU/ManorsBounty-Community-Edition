package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedPurpleSugarCaneBlock
extends ItemPottedBlock {
    public PottedPurpleSugarCaneBlock() {
        super(() -> (Block)ManorsBountyModBlocks.PURPLE_SUGAR_CANE_BLOCK.get(), () -> (Item)ManorsBountyModItems.PURPLE_SUGAR_CANE.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_PURPLE_SUGAR_CANE.get());
    }
}

