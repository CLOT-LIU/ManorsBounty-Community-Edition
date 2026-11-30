package com.besson.manors_bounty.procedures;

import net.minecraft.network.chat.Component;

public class DrawerTitleReturnProcedure {
    public static String execute() {
        return Component.translatable((String)"title.manors_bounty.drawer").getString();
    }
}

