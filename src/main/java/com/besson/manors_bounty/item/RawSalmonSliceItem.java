package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class RawSalmonSliceItem
extends Item {
    public RawSalmonSliceItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationMod(0.1f).meat().build()));
    }
}

