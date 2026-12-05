package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import com.besson.manors_bounty.init.BlocksPart3;

public class DurianMileCrepeCakeItem
extends ItemNameBlockItem {
    public DurianMileCrepeCakeItem() {
        super((Block)BlocksPart3.DURIAN_MILE_CREPE_CAKE_BLOCK.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationMod(0.3f).build()));
    }

    public InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown()) {
            return super.useOn(context);
        }
        return InteractionResult.PASS;
    }
}

