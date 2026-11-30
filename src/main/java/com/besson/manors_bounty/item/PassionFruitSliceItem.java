package com.besson.manors_bounty.item;

import com.besson.manors_bounty.procedures.PassionFruitSlicePlantProcedure;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.LevelAccessor;

public class PassionFruitSliceItem
extends Item {
    public PassionFruitSliceItem() {
        super(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.3f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }

    public InteractionResult useOn(UseOnContext context) {
        super.useOn(context);
        return PassionFruitSlicePlantProcedure.execute((LevelAccessor)context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getLevel().getBlockState(context.getClickedPos()), context.getClickedFace(), (Entity)context.getPlayer(), context.getItemInHand());
    }
}

