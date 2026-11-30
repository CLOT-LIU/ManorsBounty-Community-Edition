package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class DriedNutmegItem
extends Item {
    public DriedNutmegItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.6f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

