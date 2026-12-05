package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart2;

public class DragonFruitItem
extends ItemNameBlockItem {
    public DragonFruitItem() {
        super((Block)BlocksPart2.DRAGON_FRUIT_BLOCK.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationMod(0.3f).build()));
    }

    public InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown()) {
            return super.useOn(context);
        }
        return InteractionResult.PASS;
    }
}

