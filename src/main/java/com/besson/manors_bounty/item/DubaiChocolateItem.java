package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class DubaiChocolateItem
extends Item {
    public DubaiChocolateItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(10).saturationMod(0.6f).build()));
    }
}

