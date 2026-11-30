package com.besson.manors_bounty.procedures;

import net.minecraft.network.chat.Component;

public class EggIncubatorTipsProcedure {
    public static String execute() {
        return Component.translatable((String)"tips.manors_bounty.can_put_in_items").getString() + "\n \u00a79#manors_bounty:hatchable_eggs*3";
    }
}

