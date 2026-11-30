package com.besson.manors_bounty.item;

import com.besson.manors_bounty.procedures.CucumberSeedPlantProcedure;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.LevelAccessor;

public class CucumberSeedItem
extends Item {
    public CucumberSeedItem() {
        super(new Item.Properties());
    }

    public InteractionResult useOn(UseOnContext context) {
        super.useOn(context);
        return CucumberSeedPlantProcedure.execute((LevelAccessor)context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getLevel().getBlockState(context.getClickedPos()), context.getClickedFace(), (Entity)context.getPlayer(), context.getItemInHand());
    }
}

