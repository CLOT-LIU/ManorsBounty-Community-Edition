package com.besson.manors_bounty.procedures;

import java.util.List;
import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.util.NonNullSupplier;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.ItemsFood;

@Mod.EventBusSubscriber(value={Dist.CLIENT})
public class TomatoTooltipsProcedure {
    @OnlyIn(value=Dist.CLIENT)
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        TomatoTooltipsProcedure.execute((Event)event, (Entity)event.getEntity(), event.getItemStack(), event.getToolTip());
    }

    public static void execute(Entity entity, ItemStack itemstack, List<Component> tooltip) {
        TomatoTooltipsProcedure.execute(null, entity, itemstack, tooltip);
    }

    private static void execute(@Nullable Event event, Entity entity, ItemStack itemstack, List<Component> tooltip) {
        if (entity == null || tooltip == null) {
            return;
        }
        if (itemstack.getItem() == ItemsPlain.TOMATO.get() || itemstack.getItem() == ItemsFood.TOMATO_SLICE.get()) {
            if (!((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).eat_tomato) {
                tooltip.add((Component)Component.literal((String)("\u00a7c" + Component.translatable((String)"effect.minecraft.poison").getString() + " ? (??:??)")));
            } else {
                tooltip.add((Component)Component.literal((String)Component.translatable((String)"tips.manors_bounty.tomato_tips_after").getString()));
            }
        }
    }
}

