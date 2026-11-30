package com.besson.manors_bounty.item;

import com.besson.manors_bounty.procedures.BigPieSlicePlaceProcedure;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.LevelAccessor;

public class CherriesPieSliceItem
extends Item {
    public CherriesPieSliceItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationMod(0.3f).build()));
    }

    public InteractionResult useOn(UseOnContext context) {
        super.useOn(context);
        return BigPieSlicePlaceProcedure.execute((LevelAccessor)context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getClickedFace(), (Entity)context.getPlayer(), context.getItemInHand());
    }
}

