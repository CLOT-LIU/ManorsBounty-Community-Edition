package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart5;

public class JuniperBerryItem
extends ItemNameBlockItem {
    public JuniperBerryItem() {
        super((Block)BlocksPart5.ALPINE_TREE_SAPLING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.1f).build()));
    }
}

