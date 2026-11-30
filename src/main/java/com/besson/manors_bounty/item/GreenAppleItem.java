package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class GreenAppleItem
extends Item {
    public GreenAppleItem() {
        super(new Item.Properties().rarity(Rarity.EPIC).food(new FoodProperties.Builder().nutrition(5).saturationMod(0.3f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

