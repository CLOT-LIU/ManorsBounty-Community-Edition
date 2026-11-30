package com.besson.manors_bounty.item;

import com.besson.manors_bounty.procedures.AlfalfaKickEntityProcedure;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class AlfalfaItem
extends Item {
    public AlfalfaItem() {
        super(new Item.Properties());
    }

    public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
        boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
        AlfalfaKickEntityProcedure.execute(entity, (Entity)sourceentity);
        return retval;
    }
}

