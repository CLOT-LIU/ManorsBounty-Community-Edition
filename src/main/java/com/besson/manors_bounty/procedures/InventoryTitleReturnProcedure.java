package com.besson.manors_bounty.procedures;

import net.minecraft.network.chat.Component;

public class InventoryTitleReturnProcedure {
    public static String execute() {
        return Component.translatable((String)"title.manors_bounty.inventory").getString();
    }
}

