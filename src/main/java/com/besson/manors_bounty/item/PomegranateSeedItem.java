package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public class PomegranateSeedItem
extends ItemNameBlockItem {
    public PomegranateSeedItem() {
        super((Block)ManorsBountyModBlocks.POMEGRANATE_TREE_SAPLING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationMod(0.3f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 16;
    }
}

