package com.besson.manors_bounty.procedures;

import java.text.DecimalFormat;
import java.util.List;
import javax.annotation.Nullable;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import com.besson.manors_bounty.procedures.ClientDoFruitEffectEnableCheckProcedure;
import com.besson.manors_bounty.procedures.FruitEffectTipsTypeLinesProcedure;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.util.NonNullSupplier;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value={Dist.CLIENT})
public class FruitEffectTipsProcedure {
    @OnlyIn(value=Dist.CLIENT)
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        FruitEffectTipsProcedure.execute((Event)event, (Entity)event.getEntity(), event.getItemStack(), event.getToolTip());
    }

    public static void execute(Entity entity, ItemStack itemstack, List<Component> tooltip) {
        FruitEffectTipsProcedure.execute(null, entity, itemstack, tooltip);
    }

    private static void execute(@Nullable Event event, Entity entity, ItemStack itemstack, List<Component> tooltip) {
        if (entity == null || tooltip == null) {
            return;
        }
        String effect_name = "";
        Object b_type_level_and_time = "";
        Object c_type_level_and_time = "";
        String effect_tag = "";
        Object rare_b_type_level_and_time = "";
        Object rare_c_type_level_and_time = "";
        if (ClientDoFruitEffectEnableCheckProcedure.execute(entity)) {
            b_type_level_and_time = " IV (" + new DecimalFormat("##").format(((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).b_type_foods_effect_time_client / 1200.0) + ":00)";
            c_type_level_and_time = " VIII (" + new DecimalFormat("##").format(((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).c_type_foods_effect_time_client / 1200.0) + ":00)";
            rare_b_type_level_and_time = "VI (" + new DecimalFormat("##").format(((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).rare_b_type_foods_effect_time_client / 1200.0) + ":00)";
            rare_c_type_level_and_time = "X (" + new DecimalFormat("##").format(((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).rare_c_type_foods_effect_time_client / 1200.0) + ":00)";
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_rosa_hedge")))) {
                effect_tag = "manors_bounty:effect_rosa_hedge";
                effect_name = Component.translatable((String)"effect.manors_bounty.rosa_hedge").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_rutin_lemonene")))) {
                effect_tag = "manors_bounty:effect_rutin_lemonene";
                effect_name = Component.translatable((String)"effect.manors_bounty.rutin_lemonene").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_bursting_berry")))) {
                effect_tag = "manors_bounty:effect_bursting_berry";
                effect_name = Component.translatable((String)"effect.manors_bounty.bursting_berry").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_cherry_blossoms_weeping")))) {
                effect_tag = "manors_bounty:effect_cherry_blossoms_weeping";
                effect_name = Component.translatable((String)"effect.manors_bounty.cherry_blossoms_weeping").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_momentary_meteor")))) {
                effect_tag = "manors_bounty:effect_momentary_meteor";
                effect_name = Component.translatable((String)"effect.manors_bounty.momentary_meteor").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_summer_heatwave")))) {
                effect_tag = "manors_bounty:effect_summer_heatwave";
                effect_name = Component.translatable((String)"effect.manors_bounty.summer_heatwave").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_original_evolution")))) {
                effect_tag = "manors_bounty:effect_original_evolution";
                effect_name = Component.translatable((String)"effect.manors_bounty.original_evolution").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_melon_gravity")))) {
                effect_tag = "manors_bounty:effect_melon_gravity";
                effect_name = Component.translatable((String)"effect.manors_bounty.melon_gravity").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_sea_touch")))) {
                effect_tag = "manors_bounty:effect_sea_touch";
                effect_name = Component.translatable((String)"effect.manors_bounty.sea_touch").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_hacked_thorns")))) {
                effect_tag = "manors_bounty:effect_hacked_thorns";
                effect_name = Component.translatable((String)"effect.manors_bounty.hacked_thorns").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_kiwing_whereabouts")))) {
                effect_tag = "manors_bounty:effect_kiwing_whereabouts";
                effect_name = Component.translatable((String)"effect.manors_bounty.kiwing_whereabouts").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_lurking_danger")))) {
                effect_tag = "manors_bounty:effect_lurking_danger";
                effect_name = Component.translatable((String)"effect.manors_bounty.lurking_danger").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_gem_excavation")))) {
                effect_tag = "manors_bounty:effect_gem_excavation";
                effect_name = Component.translatable((String)"effect.manors_bounty.gem_excavation").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_poison_heal_medicine")))) {
                effect_tag = "manors_bounty:effect_poison_heal_medicine";
                effect_name = Component.translatable((String)"effect.manors_bounty.poison_heal_medicine").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_happy_aura")))) {
                effect_tag = "manors_bounty:effect_happy_aura";
                effect_name = Component.translatable((String)"effect.manors_bounty.happy_aura").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_dark_wrath")))) {
                effect_tag = "manors_bounty:effect_dark_wrath";
                effect_name = Component.translatable((String)"effect.manors_bounty.dark_wrath").getString();
                FruitEffectTipsTypeLinesProcedure.execute(itemstack, (String)b_type_level_and_time, (String)c_type_level_and_time, effect_name, effect_tag, (String)rare_b_type_level_and_time, (String)rare_c_type_level_and_time, tooltip);
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:a_type_foods"))) && !Screen.hasShiftDown()) {
                tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.fruit_effect_shift_check").getString()));
            }
        }
    }
}

