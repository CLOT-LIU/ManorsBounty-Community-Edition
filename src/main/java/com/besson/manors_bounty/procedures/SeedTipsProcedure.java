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
public class SeedTipsProcedure {
    @OnlyIn(value=Dist.CLIENT)
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        SeedTipsProcedure.execute((Event)event, event.getItemStack(), event.getToolTip());
    }

    public static void execute(ItemStack itemstack, List<Component> tooltip) {
        SeedTipsProcedure.execute(null, itemstack, tooltip);
    }

    private static void execute(@Nullable Event event, ItemStack itemstack, List<Component> tooltip) {
        if (tooltip == null) {
            return;
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:normal_dirt_seeds")))) {
            if (Screen.hasShiftDown()) {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.normal_dirt_seed_tips").getString()));
            } else {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_shift_check").getString()));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:normal_farmland_seeds")))) {
            if (Screen.hasShiftDown()) {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.normal_farmland_seed_tips").getString()));
            } else {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_shift_check").getString()));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:special_seeds")))) {
            if (Screen.hasShiftDown()) {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.special_seed_tips").getString()));
            } else {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_shift_check").getString()));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:vine_seeds")))) {
            if (Screen.hasShiftDown()) {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.vine_seed_tips").getString()));
            } else {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_shift_check").getString()));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:black_farmland_seeds")))) {
            if (Screen.hasShiftDown()) {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.black_farmland_seed_tips").getString()));
            } else {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_shift_check").getString()));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:water_dirt_seeds")))) {
            if (Screen.hasShiftDown()) {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.water_dirt_seed_tips").getString()));
            } else {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_shift_check").getString()));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:end_seeds")))) {
            if (Screen.hasShiftDown()) {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.end_seed_tips").getString()));
            } else {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_shift_check").getString()));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:sand_seeds")))) {
            if (Screen.hasShiftDown()) {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.sand_seed_tips").getString()));
            } else {
                tooltip.add(1, (Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_shift_check").getString()));
            }
        }
    }
}

