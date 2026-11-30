package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class FriedPorkchopItem
extends Item {
    public FriedPorkchopItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(10).saturationMod(0.85f).meat().build()));
    }
}

