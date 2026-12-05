package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import com.besson.manors_bounty.init.ItemsFood;

public class GoldenAppleSliceTipsProcedure {
    public static String execute(ItemStack itemstack) {
        if (itemstack.getItem() == ItemsFood.GOLDEN_APPLE_SLICE.get()) {
            return "\u00a79" + Component.translatable((String)"effect.minecraft.absorption").getString() + " (01:40)\n\u00a79" + Component.translatable((String)"effect.minecraft.regeneration").getString() + " II (00:02)";
        }
        if (itemstack.getItem() == ItemsFood.ENCHANTED_GOLDEN_APPLE_SLICE.get()) {
            return "\u00a79" + Component.translatable((String)"effect.minecraft.absorption").getString() + " IV (01:40)\n\u00a79" + Component.translatable((String)"effect.minecraft.regeneration").getString() + " II (00:07)\n\u00a79" + Component.translatable((String)"effect.minecraft.fire_resistance").getString() + " (01:40)\n\u00a79" + Component.translatable((String)"effect.minecraft.resistance").getString() + " (01:40)";
        }
        return "";
    }
}

