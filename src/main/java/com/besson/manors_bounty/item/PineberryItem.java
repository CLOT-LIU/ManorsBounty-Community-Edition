package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class PineberryItem
extends Item {
    public PineberryItem() {
        super(new Item.Properties().rarity(Rarity.EPIC).food(new FoodProperties.Builder().nutrition(2).saturationMod(0.2f).build()));
    }
}

