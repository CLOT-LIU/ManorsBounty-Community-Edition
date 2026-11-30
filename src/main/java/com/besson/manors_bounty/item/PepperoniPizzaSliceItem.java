package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class PepperoniPizzaSliceItem
extends Item {
    public PepperoniPizzaSliceItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationMod(0.6f).build()));
    }
}

