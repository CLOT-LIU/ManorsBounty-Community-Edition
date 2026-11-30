package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class HalfOfAvocadoItem
extends Item {
    public HalfOfAvocadoItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationMod(0.3f).build()));
    }
}

