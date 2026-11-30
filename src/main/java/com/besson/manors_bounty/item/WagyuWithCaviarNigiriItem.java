package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class WagyuWithCaviarNigiriItem
extends Item {
    public WagyuWithCaviarNigiriItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationMod(0.65f).build()));
    }
}

