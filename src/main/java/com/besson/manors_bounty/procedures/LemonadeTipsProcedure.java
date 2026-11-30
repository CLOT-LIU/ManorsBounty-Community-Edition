package com.besson.manors_bounty.procedures;

import net.minecraft.network.chat.Component;

public class LemonadeTipsProcedure {
    public static String execute() {
        return Component.translatable((String)"tips.manors_bounty.lemonade_tips").getString();
    }
}

