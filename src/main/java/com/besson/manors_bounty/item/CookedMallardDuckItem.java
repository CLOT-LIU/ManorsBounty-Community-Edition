package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class CookedMallardDuckItem
extends Item {
    public CookedMallardDuckItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(10).saturationMod(0.6f).meat().build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 48;
    }
}

