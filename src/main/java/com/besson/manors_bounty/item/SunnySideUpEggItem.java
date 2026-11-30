package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class SunnySideUpEggItem
extends Item {
    public SunnySideUpEggItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationMod(0.8f).build()));
    }
}

