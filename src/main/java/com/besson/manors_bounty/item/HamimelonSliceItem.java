package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class HamimelonSliceItem
extends Item {
    public HamimelonSliceItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.3f).build()));
    }
}

