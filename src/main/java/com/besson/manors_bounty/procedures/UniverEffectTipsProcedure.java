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
public class UniverEffectTipsProcedure {
    @OnlyIn(value=Dist.CLIENT)
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        UniverEffectTipsProcedure.execute((Event)event, event.getItemStack(), event.getToolTip());
    }

    public static void execute(ItemStack itemstack, List<Component> tooltip) {
        UniverEffectTipsProcedure.execute(null, itemstack, tooltip);
    }

    private static void execute(@Nullable Event event, ItemStack itemstack, List<Component> tooltip) {
        if (tooltip == null) {
            return;
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:glass_of_wine_effect")))) {
            tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.tipsy").getString() + " II (1:30)")));
            tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.effect_when_tipsy").getString()));
            tooltip.add((Component)Component.literal((String)("\u00a7c" + Component.translatable((String)"effect.minecraft.nausea").getString() + " II (1:30)")));
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:wine")))) {
            tooltip.add((Component)Component.literal((String)("\u00a7c" + Component.translatable((String)"effect.minecraft.nausea").getString() + " II (1:30)")));
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:coffee_effect")))) {
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:weak_coffee")))) {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.inner_focus").getString() + " II (4:00)")));
            } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:strong_coffee")))) {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.inner_focus").getString() + " VI (8:00)")));
            } else {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.inner_focus").getString() + " IV (6:00)")));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:paleteria_effect")))) {
            tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.ice_barrier").getString() + " VI (6:00)")));
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:ice_cream_effect")))) {
            tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.snow_veil").getString() + " VI (6:00)")));
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:tea_effect")))) {
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:milk_tea")))) {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.purity").getString() + " II")));
            } else {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.fragrant").getString() + " II")));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_effect")))) {
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_level_6")))) {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.wallnut_first_aid").getString() + " VI (6:00)")));
            } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_level_5")))) {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.wallnut_first_aid").getString() + " V (6:00)")));
            } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_level_4")))) {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.wallnut_first_aid").getString() + " IV (6:00)")));
            } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_level_3")))) {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.wallnut_first_aid").getString() + " III (6:00)")));
            } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_level_2")))) {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.wallnut_first_aid").getString() + " II (6:00)")));
            } else {
                tooltip.add((Component)Component.literal((String)("\u00a79" + Component.translatable((String)"effect.manors_bounty.wallnut_first_aid").getString() + "  (6:00)")));
            }
        }
    }
}

