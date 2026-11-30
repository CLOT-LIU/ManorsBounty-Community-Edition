package com.besson.manors_bounty.procedures;

import net.minecraft.network.chat.Component;

public class CabinetTitleReturnProcedure {
    public static String execute() {
        return Component.translatable((String)"title.manors_bounty.cabinet").getString();
    }
}

