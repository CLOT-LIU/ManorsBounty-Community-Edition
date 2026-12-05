package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart6;

public class HollyBerryItem
extends ItemNameBlockItem {
    public HollyBerryItem() {
        super((Block)BlocksPart6.HOLLY_TREE_SAPLING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.1f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 24;
    }
}

