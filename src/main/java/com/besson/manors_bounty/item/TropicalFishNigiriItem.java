package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class TropicalFishNigiriItem
extends Item {
    public TropicalFishNigiriItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationMod(0.65f).build()));
    }
}

