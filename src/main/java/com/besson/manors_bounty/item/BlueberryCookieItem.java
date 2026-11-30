package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class BlueberryCookieItem
extends Item {
    public BlueberryCookieItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationMod(0.1f).build()));
    }
}

