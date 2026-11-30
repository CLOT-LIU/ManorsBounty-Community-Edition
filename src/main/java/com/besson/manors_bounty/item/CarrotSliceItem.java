package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class CarrotSliceItem
extends Item {
    public CarrotSliceItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationMod(0.6f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

