package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class ShawarmaItem
extends Item {
    public ShawarmaItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(28).saturationMod(0.6f).build()));
    }
}

