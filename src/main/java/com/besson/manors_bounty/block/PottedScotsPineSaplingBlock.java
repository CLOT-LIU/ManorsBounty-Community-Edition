package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedScotsPineSaplingBlock
extends ItemPottedBlock {
    public PottedScotsPineSaplingBlock() {
        super(() -> (Block)ManorsBountyModBlocks.SCOTS_PINE_SAPLING.get(), () -> (Item)ManorsBountyModItems.SCOTS_PINE_CONE.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_SCOTS_PINE_SAPLING.get());
    }
}

