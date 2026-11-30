package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class RawTurkeyDrumstickItem
extends Item {
    public RawTurkeyDrumstickItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.1f).meat().build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

