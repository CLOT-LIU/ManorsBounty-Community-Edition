package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class CheckerboardCookieItem
extends Item {
    public CheckerboardCookieItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationMod(0.6f).build()));
    }
}

