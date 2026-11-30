package com.besson.manors_bounty.procedures;

import net.minecraft.network.chat.Component;

public class CinderTipsProcedure {
    public static String execute() {
        return Component.translatable((String)"tips.manors_bounty.cinder_tips").getString();
    }
}

