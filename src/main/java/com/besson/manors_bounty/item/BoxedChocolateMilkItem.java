package com.besson.manors_bounty.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;

public class BoxedChocolateMilkItem
extends Item {
    public BoxedChocolateMilkItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationMod(0.1f).alwaysEat().build()));
    }

    public UseAnim getUseAnimation(ItemStack itemstack) {
        return UseAnim.DRINK;
    }
}

