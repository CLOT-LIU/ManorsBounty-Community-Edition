package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.procedures.BlueberryRightClickAirProcedure;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart1;

public class BlueberryItem
extends ItemNameBlockItem {
    public BlueberryItem() {
        super((Block)BlocksPart1.BLUEBERRY_BUSH.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.1f).build()));
    }

    public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
        InteractionResultHolder ar = super.use(world, entity, hand);
        BlueberryRightClickAirProcedure.execute((LevelAccessor)world, entity.getX(), entity.getY(), entity.getZ(), entity);
        return ar;
    }
}

