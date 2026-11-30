package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class CookedPineappleSliceItem
extends Item {
    public CookedPineappleSliceItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationMod(0.3f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

