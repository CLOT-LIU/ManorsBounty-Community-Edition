package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class AvocadoEggBakeItem
extends Item {
    public AvocadoEggBakeItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationMod(0.6f).build()));
    }
}

