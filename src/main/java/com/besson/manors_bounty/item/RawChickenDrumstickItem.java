package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class RawChickenDrumstickItem
extends Item {
    public RawChickenDrumstickItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationMod(0.1f).meat().build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

