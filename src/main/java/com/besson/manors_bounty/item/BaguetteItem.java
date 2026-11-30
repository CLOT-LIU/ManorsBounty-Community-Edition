package com.besson.manors_bounty.item;

import com.besson.manors_bounty.procedures.BaguetteBlockPlaceProcedure;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.LevelAccessor;

public class BaguetteItem
extends Item {
    public BaguetteItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(12).saturationMod(0.6f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 64;
    }

    public InteractionResult useOn(UseOnContext context) {
        super.useOn(context);
        return BaguetteBlockPlaceProcedure.execute((LevelAccessor)context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getClickedFace(), (Entity)context.getPlayer(), context.getItemInHand());
    }
}

