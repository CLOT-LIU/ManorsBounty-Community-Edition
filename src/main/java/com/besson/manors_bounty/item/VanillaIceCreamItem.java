package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class VanillaIceCreamItem
extends Item {
    public VanillaIceCreamItem() {
        super(new Item.Properties().stacksTo(16).food(new FoodProperties.Builder().nutrition(6).saturationMod(0.3f).build()));
    }
}

