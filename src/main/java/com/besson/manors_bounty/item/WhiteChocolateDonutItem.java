package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class WhiteChocolateDonutItem
extends Item {
    public WhiteChocolateDonutItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(9).saturationMod(0.65f).build()));
    }
}

