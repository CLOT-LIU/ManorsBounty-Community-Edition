package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class EmmentalCheeseWedgeItem
extends Item {
    public EmmentalCheeseWedgeItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationMod(0.8f).build()));
    }
}

