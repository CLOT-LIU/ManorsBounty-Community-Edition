package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.ItemsFood;
import com.besson.manors_bounty.init.BlocksPart5;
import com.besson.manors_bounty.init.BlocksPart6;

public class PottedTeaTreeBlock
extends ItemPottedBlock {
    public PottedTeaTreeBlock() {
        super(() -> (Block)BlocksPart5.TEA_TREE.get(), () -> (Item)ItemsFood.TEA_LEAVES.get());
        this.registerMapping(() -> (Block)BlocksPart6.POTTED_TEA_TREE.get());
    }
}

