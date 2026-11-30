package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class AvocadoNigiriItem
extends Item {
    public AvocadoNigiriItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationMod(0.65f).build()));
    }
}

