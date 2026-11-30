package com.besson.manors_bounty.procedures;

import net.minecraft.network.chat.Component;

public class HayNestTipsProcedure {
    public static String execute() {
        return Component.translatable((String)"tips.manors_bounty.can_put_in_items").getString() + "\n \u00a79#forge:eggs*3\n \u00a79#forge:feathers*3";
    }
}

