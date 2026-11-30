package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class NoriItem
extends Item {
    public NoriItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationMod(0.65f).build()));
    }
}

