package com.besson.manors_bounty.procedures;

import net.minecraft.network.chat.Component;

public class PlateTipsProcedure {
    public static String execute() {
        return Component.translatable((String)"tips.manors_bounty.can_put_in_items").getString() + "\n" + Component.translatable((String)"tips.manors_bounty.any_foods").getString() + "*4";
    }
}

