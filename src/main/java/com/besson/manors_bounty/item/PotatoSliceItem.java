package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class PotatoSliceItem
extends Item {
    public PotatoSliceItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationMod(0.1f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

