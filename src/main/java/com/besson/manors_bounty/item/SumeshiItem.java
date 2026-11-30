package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class SumeshiItem
extends Item {
    public SumeshiItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationMod(0.6f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

