package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class BlackcurrantMacaronItem
extends Item {
    public BlackcurrantMacaronItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationMod(0.6f).build()));
    }
}

