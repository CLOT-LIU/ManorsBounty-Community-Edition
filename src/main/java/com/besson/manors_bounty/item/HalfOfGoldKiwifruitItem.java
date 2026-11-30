package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class HalfOfGoldKiwifruitItem
extends Item {
    public HalfOfGoldKiwifruitItem() {
        super(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationMod(0.3f).build()));
    }
}

