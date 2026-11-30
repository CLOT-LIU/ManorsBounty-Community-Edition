package com.besson.manors_bounty.procedures;

import java.util.List;
import javax.annotation.Nullable;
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
public class RareVariantsTipsProcedure {
    @OnlyIn(value=Dist.CLIENT)
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        RareVariantsTipsProcedure.execute((Event)event, event.getItemStack(), event.getToolTip());
    }

    public static void execute(ItemStack itemstack, List<Component> tooltip) {
        RareVariantsTipsProcedure.execute(null, itemstack, tooltip);
    }

    private static void execute(@Nullable Event event, ItemStack itemstack, List<Component> tooltip) {
        if (tooltip == null) {
            return;
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_variants")))) {
            tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.rare_variants").getString()));
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
            tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.rare_type_foods").getString()));
        }
    }
}

