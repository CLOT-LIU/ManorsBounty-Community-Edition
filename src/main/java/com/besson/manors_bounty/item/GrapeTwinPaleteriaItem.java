package com.besson.manors_bounty.item;

import java.util.List;
import com.besson.manors_bounty.procedures.GrapeTwinPaleteriaBreakProcedure;
import com.besson.manors_bounty.procedures.GrapeTwinPaleteriaTipsProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class GrapeTwinPaleteriaItem
extends Item {
    public GrapeTwinPaleteriaItem() {
        super(new Item.Properties().stacksTo(16));
    }

    public void appendHoverText(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, level, list, flag);
        Entity entity = itemstack.getEntityRepresentation();
        String hoverText = GrapeTwinPaleteriaTipsProcedure.execute();
        if (hoverText != null) {
            for (String line : hoverText.split("\n")) {
                list.add((Component)Component.literal((String)line));
            }
        }
    }

    public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
        InteractionResultHolder ar = super.use(world, entity, hand);
        GrapeTwinPaleteriaBreakProcedure.execute((LevelAccessor)world, entity.getX(), entity.getY(), entity.getZ(), entity, (ItemStack)ar.getObject());
        return ar;
    }
}

