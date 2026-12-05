package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart6;

public class CashewItem
extends ItemNameBlockItem {
    public CashewItem() {
        super((Block)BlocksPart6.CASHEW_TREE_SAPLING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationMod(0.6f).build()));
    }
}

