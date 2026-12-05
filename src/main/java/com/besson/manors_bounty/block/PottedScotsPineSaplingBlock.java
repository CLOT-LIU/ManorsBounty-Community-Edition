package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart6;

public class PottedScotsPineSaplingBlock
extends ItemPottedBlock {
    public PottedScotsPineSaplingBlock() {
        super(() -> (Block)BlocksPart6.SCOTS_PINE_SAPLING.get(), () -> (Item)ItemsPlain.SCOTS_PINE_CONE.get());
        this.registerMapping(() -> (Block)BlocksPart6.POTTED_SCOTS_PINE_SAPLING.get());
    }
}

