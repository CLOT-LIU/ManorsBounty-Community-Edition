package com.besson.manors_bounty.procedures;

import net.minecraft.world.item.ItemStack;

public class TextureNumberCheck4Procedure {
    public static double execute(ItemStack itemstack) {
        int currentCount = itemstack.getCount();
        int maxStackSize = itemstack.getMaxStackSize();
        int difference = maxStackSize - currentCount;
        return difference % 4;
    }
}

