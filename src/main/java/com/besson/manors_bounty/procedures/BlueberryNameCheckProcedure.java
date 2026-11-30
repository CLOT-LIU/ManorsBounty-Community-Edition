package com.besson.manors_bounty.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class BlueberryNameCheckProcedure {
    public static double execute(Entity entity, ItemStack itemstack) {
        if (entity == null) {
            return 0.0;
        }
        if (itemstack.getDisplayName().getString().equals("[Electric Blueberry]") || itemstack.getDisplayName().getString().equals("[\u7535\u51fb\u84dd\u8393]")) {
            Player _plrCldCheck5;
            if (entity instanceof Player && (_plrCldCheck5 = (Player)entity).getCooldowns().isOnCooldown(itemstack.getItem())) {
                return 2.0;
            }
            return 1.0;
        }
        return 0.0;
    }
}

