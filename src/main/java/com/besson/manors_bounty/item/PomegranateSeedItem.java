package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart6;

public class PomegranateSeedItem
extends ItemNameBlockItem {
    public PomegranateSeedItem() {
        super((Block)BlocksPart6.POMEGRANATE_TREE_SAPLING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationMod(0.3f).build()));
    }

    public int getUseDuration(ItemStack itemstack) {
        return 16;
    }
}

