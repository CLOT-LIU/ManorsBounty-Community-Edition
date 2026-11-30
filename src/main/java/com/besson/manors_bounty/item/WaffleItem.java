package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class WaffleItem
extends Item {
    public WaffleItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationMod(0.6f).build()));
    }
}

