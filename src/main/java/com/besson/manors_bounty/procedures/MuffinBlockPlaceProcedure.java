package com.besson.manors_bounty.procedures;

import java.util.Locale;
import com.besson.manors_bounty.procedures.ShiftDownPileVariableBlockPlaceProcedure;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;

public class MuffinBlockPlaceProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Direction direction, Entity entity, ItemStack itemstack) {
        if (direction == null || entity == null) {
            return InteractionResult.PASS;
        }
        return ShiftDownPileVariableBlockPlaceProcedure.execute(world, x, y, z, ((Block)ForgeRegistries.BLOCKS.getValue(ResourceLocation.parse((ForgeRegistries.ITEMS.getKey(itemstack.getItem()).toString() + "_block").toLowerCase(Locale.ENGLISH)))).defaultBlockState(), direction, entity, itemstack, 3.0);
    }
}

