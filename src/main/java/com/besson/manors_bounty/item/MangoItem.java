package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class MangoItem
extends Item {
    public MangoItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationMod(0.3f).build()));
    }
}

