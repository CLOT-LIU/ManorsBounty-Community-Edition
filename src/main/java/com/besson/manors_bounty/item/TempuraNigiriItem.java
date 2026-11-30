package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class TempuraNigiriItem
extends Item {
    public TempuraNigiriItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(11).saturationMod(0.65f).build()));
    }
}

