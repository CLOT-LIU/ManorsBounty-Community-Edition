package com.besson.manors_bounty.procedures;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value={Dist.CLIENT})
public class BigCarpetTipsProcedure {
    @OnlyIn(value=Dist.CLIENT)
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        BigCarpetTipsProcedure.execute((Event)event, event.getItemStack(), event.getToolTip());
    }

    public static void execute(ItemStack itemstack, List<Component> tooltip) {
        BigCarpetTipsProcedure.execute(null, itemstack, tooltip);
    }

    private static void execute(@Nullable Event event, ItemStack itemstack, List<Component> tooltip) {
        if (tooltip == null) {
            return;
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:big_carpet")))) {
            if (Screen.hasShiftDown()) {
                tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.big_carpet_line_1").getString()));
                tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.big_carpet_line_2").getString()));
                tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.big_carpet_line_3").getString()));
                tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.big_carpet_line_4").getString()));
                tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.big_carpet_line_5").getString()));
            } else {
                tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_shift_check").getString()));
            }
        }
    }
}

