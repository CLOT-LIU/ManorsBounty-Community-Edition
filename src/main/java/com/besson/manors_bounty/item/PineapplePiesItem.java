package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class PineapplePiesItem
extends Item {
    public PineapplePiesItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationMod(0.35f).build()));
    }
}

