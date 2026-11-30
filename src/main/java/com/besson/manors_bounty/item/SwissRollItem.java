package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class SwissRollItem
extends Item {
    public SwissRollItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(9).saturationMod(0.6f).build()));
    }
}

