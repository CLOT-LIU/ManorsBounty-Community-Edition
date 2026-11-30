package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class SirimiCrabStickNigiriItem
extends Item {
    public SirimiCrabStickNigiriItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationMod(0.65f).build()));
    }
}

