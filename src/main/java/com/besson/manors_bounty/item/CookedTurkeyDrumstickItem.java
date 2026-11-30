package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class CookedTurkeyDrumstickItem
extends Item {
    public CookedTurkeyDrumstickItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationMod(0.6f).meat().build()));
    }
}

