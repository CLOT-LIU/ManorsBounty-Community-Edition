package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart4;

public class DeformedGlassBottleItem
extends ItemNameBlockItem {
    public DeformedGlassBottleItem() {
        super((Block)BlocksPart4.DEFORMED_GLASS_BOTTLE_BLOCK.get(), new Item.Properties());
    }

    public InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown()) {
            return super.useOn(context);
        }
        return InteractionResult.PASS;
    }
}

