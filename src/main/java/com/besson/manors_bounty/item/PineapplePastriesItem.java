package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class PineapplePastriesItem
extends Item {
    public PineapplePastriesItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationMod(0.6f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

