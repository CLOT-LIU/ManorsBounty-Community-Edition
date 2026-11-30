package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class PretzelsItem
extends Item {
    public PretzelsItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationMod(0.6f).build()));
    }
}

