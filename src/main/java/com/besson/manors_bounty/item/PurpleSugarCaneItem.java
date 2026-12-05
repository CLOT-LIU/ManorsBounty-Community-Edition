package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart4;

public class PurpleSugarCaneItem
extends ItemNameBlockItem {
    public PurpleSugarCaneItem() {
        super((Block)BlocksPart4.PURPLE_SUGAR_CANE_BLOCK.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationMod(0.1f).alwaysEat().build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 48;
    }
}

