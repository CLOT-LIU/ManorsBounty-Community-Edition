package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart2;

public class PancakeItem
extends ItemNameBlockItem {
    public PancakeItem() {
        super((Block)BlocksPart2.PANCAKE_BLOCK.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationMod(0.6f).build()));
    }

    public InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown()) {
            return super.useOn(context);
        }
        return InteractionResult.PASS;
    }
}

