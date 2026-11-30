package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class GoldKiwifruitSliceItem
extends Item {
    public GoldKiwifruitSliceItem() {
        super(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(2).saturationMod(0.3f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

