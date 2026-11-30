package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class SuspiciousMoldItem
extends Item {
    public SuspiciousMoldItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(0).saturationMod(0.0f).build()));
    }
}

