package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedTeaTreeBlock
extends ItemPottedBlock {
    public PottedTeaTreeBlock() {
        super(() -> (Block)ManorsBountyModBlocks.TEA_TREE.get(), () -> (Item)ManorsBountyModItems.TEA_LEAVES.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_TEA_TREE.get());
    }
}

