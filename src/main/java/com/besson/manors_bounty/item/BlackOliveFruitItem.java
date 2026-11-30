package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class BlackOliveFruitItem
extends Item {
    public BlackOliveFruitItem() {
        super(new Item.Properties().rarity(Rarity.EPIC).food(new FoodProperties.Builder().nutrition(2).saturationMod(0.6f).build()));
    }
}

