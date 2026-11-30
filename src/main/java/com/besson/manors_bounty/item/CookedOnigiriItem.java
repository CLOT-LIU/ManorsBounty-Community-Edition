package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class CookedOnigiriItem
extends Item {
    public CookedOnigiriItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationMod(0.7f).build()));
    }
}

