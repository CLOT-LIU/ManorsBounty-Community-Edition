package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import com.besson.manors_bounty.init.ItemsPlain;

public class SicklesTipsProcedure {
    public static String execute(ItemStack itemstack) {
        if (itemstack.getItem() == ItemsPlain.BONE_SICKLE.get()) {
            return Component.translatable((String)"tips.manors_bounty.when_sickle_attack").getString() + "\n" + Component.translatable((String)"tips.manors_bounty.sickle_tips_attack").getString().replace("%$a2", "\u00a723x3x3\u00a79") + "\n" + Component.translatable((String)"tips.manors_bounty.sickle_tips_attack_2").getString() + "\n" + Component.translatable((String)"tips.manors_bounty.when_sickle_click").getString() + "\n" + Component.translatable((String)"tips.manors_bounty.sickle_tips_1").getString().replace("%$a1", "\u00a723x3\u00a79") + "\n" + Component.translatable((String)"tips.manors_bounty.sickle_tips_2").getString();
        }
        if (itemstack.getItem() == ItemsPlain.IRIDIUM_SICKLE.get()) {
            return Component.translatable((String)"tips.manors_bounty.iridium_sickle_tips").getString() + "\n" + Component.translatable((String)"tips.manors_bounty.when_sickle_attack").getString() + "\n" + Component.translatable((String)"tips.manors_bounty.sickle_tips_attack").getString().replace("%$a2", "\u00a725x5x5\u00a79") + "\n" + Component.translatable((String)"tips.manors_bounty.sickle_tips_attack_2").getString() + "\n" + Component.translatable((String)"tips.manors_bounty.when_sickle_click").getString() + "\n" + Component.translatable((String)"tips.manors_bounty.sickle_tips_1").getString().replace("%$a1", "\u00a725x5\u00a79") + "\n" + Component.translatable((String)"tips.manors_bounty.sickle_tips_2").getString();
        }
        return "";
    }
}

