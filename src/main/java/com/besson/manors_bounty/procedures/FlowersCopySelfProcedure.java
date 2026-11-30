package com.besson.manors_bounty.procedures;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;

public class FlowersCopySelfProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        if (world instanceof ServerLevel) {
            ServerLevel _level = (ServerLevel)world;
            ItemEntity entityToSpawn = new ItemEntity((Level)_level, x + 0.5, y, z + 0.5, new ItemStack((ItemLike)blockstate.getBlock()));
            entityToSpawn.setPickUpDelay(10);
            _level.addFreshEntity(entityToSpawn);
        }
    }
}

