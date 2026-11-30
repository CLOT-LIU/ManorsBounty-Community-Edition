package com.besson.manors_bounty.item;

import com.besson.manors_bounty.procedures.MuffinBlockPlaceProcedure;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.LevelAccessor;

public class CranberryMuffinItem
extends Item {
    public CranberryMuffinItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationMod(0.6f).build()));
    }

    public InteractionResult useOn(UseOnContext context) {
        super.useOn(context);
        return MuffinBlockPlaceProcedure.execute((LevelAccessor)context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getClickedFace(), (Entity)context.getPlayer(), context.getItemInHand());
    }
}

