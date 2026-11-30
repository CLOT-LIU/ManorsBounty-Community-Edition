package com.besson.manors_bounty.block;

import com.besson.manors_bounty.block.ItemPottedBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PottedPomegranateSeedBlock
extends ItemPottedBlock {
    public PottedPomegranateSeedBlock() {
        super(() -> (Block)ManorsBountyModBlocks.POMEGRANATE_TREE_SAPLING.get(), () -> (Item)ManorsBountyModItems.POMEGRANATE_SEED.get());
        this.registerMapping(() -> (Block)ManorsBountyModBlocks.POTTED_POMEGRANATE_SEED.get());
    }
}

