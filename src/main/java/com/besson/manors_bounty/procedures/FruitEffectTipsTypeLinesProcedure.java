package com.besson.manors_bounty.procedures;

import java.util.List;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;

public class FruitEffectTipsTypeLinesProcedure {
    public static void execute(ItemStack itemstack, String b_type_level_and_time, String c_type_level_and_time, String effect_name, String effect_tag, String rare_b_type_level_and_time, String rare_c_type_level_and_time, List<Component> tooltip) {
        if (b_type_level_and_time == null || c_type_level_and_time == null || effect_name == null || effect_tag == null || rare_b_type_level_and_time == null || rare_c_type_level_and_time == null || tooltip == null) {
            return;
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:a_type_foods")))) {
            tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_a_type_tips").getString().replace("#%1#", effect_name)));
            if (Screen.hasShiftDown()) {
                tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.effect_when_applied").getString()));
                tooltip.add((Component)Component.literal((String)Component.translatable((String)("tips." + effect_tag + "_tips").replace(":", ".")).getString()));
                tooltip.add((Component)Component.literal((String)Component.translatable((String)("tips." + effect_tag + "_tips_2").replace(":", ".")).getString()));
            }
        } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
            if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                tooltip.add((Component)Component.literal((String)("\u00a79" + effect_name + rare_b_type_level_and_time)));
            } else if (itemstack.getUseAnimation() == UseAnim.EAT) {
                tooltip.add((Component)Component.literal((String)("\u00a79" + effect_name + rare_c_type_level_and_time)));
            }
        } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
            tooltip.add((Component)Component.literal((String)("\u00a79" + effect_name + b_type_level_and_time)));
        } else if (itemstack.getUseAnimation() == UseAnim.EAT) {
            tooltip.add((Component)Component.literal((String)("\u00a79" + effect_name + c_type_level_and_time)));
        }
    }
}

