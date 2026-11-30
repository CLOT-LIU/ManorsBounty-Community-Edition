package com.besson.manors_bounty.item;

import java.util.List;
import com.besson.manors_bounty.procedures.CinderTipsProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class CinderItem
extends Item {
    public CinderItem() {
        super(new Item.Properties());
    }

    public void appendHoverText(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, level, list, flag);
        Entity entity = itemstack.getEntityRepresentation();
        String hoverText = CinderTipsProcedure.execute();
        if (hoverText != null) {
            for (String line : hoverText.split("\n")) {
                list.add((Component)Component.literal((String)line));
            }
        }
    }
}

