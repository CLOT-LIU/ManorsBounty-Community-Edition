package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import com.besson.manors_bounty.init.ItemsPlain;

public class ThrownGoldBresseChickenEggHittingProcedure {
    public static void execute(LevelAccessor world, Entity immediatesourceentity) {
        if (immediatesourceentity == null) {
            return;
        }
        if (world instanceof ServerLevel) {
            ServerLevel _level = (ServerLevel)world;
            ItemEntity entityToSpawn = new ItemEntity((Level)_level, immediatesourceentity.getX(), immediatesourceentity.getY(), immediatesourceentity.getZ(), new ItemStack((ItemLike)ItemsPlain.GOLD_BRESSE_CHICKEN_EGG.get()));
            entityToSpawn.setPickUpDelay(10);
            _level.addFreshEntity(entityToSpawn);
        }
    }
}

