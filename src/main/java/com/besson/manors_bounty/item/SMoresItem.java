package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class SMoresItem
extends Item {
    public SMoresItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(24).saturationMod(0.6f).build()));
    }
}

