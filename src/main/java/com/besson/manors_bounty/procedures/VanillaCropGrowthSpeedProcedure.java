package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class VanillaCropGrowthSpeedProcedure {
    public static double execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        double growth_speed = 0.0;
        growth_speed = 1.0;
        Property property = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("moisture");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip1 = (IntegerProperty)property;
            n9 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue((Property)_getip1);
        } else {
            n9 = -1;
        }
        growth_speed = n9 == 7 ? (growth_speed += 3.0) : (growth_speed += 1.0);
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:black_dirt")))) {
            growth_speed += 1.0;
        }
        if (world.getLevelData().isRaining() && world.canSeeSkyFromBelowWater(BlockPos.containing((double)x, (double)y, (double)z))) {
            growth_speed += 2.0;
        }
        if ((property = world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("moisture")) instanceof IntegerProperty) {
            IntegerProperty _getip7 = (IntegerProperty)property;
            n8 = (Integer)world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)z)).getValue((Property)_getip7);
        } else {
            n8 = -1;
        }
        if (n8 == 7) {
            growth_speed += 0.75;
        } else if (world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("forge:farmland")))) {
            growth_speed += 0.25;
        }
        property = world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("moisture");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip11 = (IntegerProperty)property;
            n7 = (Integer)world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)z)).getValue((Property)_getip11);
        } else {
            n7 = -1;
        }
        if (n7 == 7) {
            growth_speed += 0.75;
        } else if (world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("forge:farmland")))) {
            growth_speed += 0.25;
        }
        property = world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("moisture");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip15 = (IntegerProperty)property;
            n6 = (Integer)world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)(z + 1.0))).getValue((Property)_getip15);
        } else {
            n6 = -1;
        }
        if (n6 == 7) {
            growth_speed += 0.75;
        } else if (world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)(z + 1.0))).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("forge:farmland")))) {
            growth_speed += 0.25;
        }
        property = world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("moisture");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip19 = (IntegerProperty)property;
            n5 = (Integer)world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)(z + 1.0))).getValue((Property)_getip19);
        } else {
            n5 = -1;
        }
        if (n5 == 7) {
            growth_speed += 0.75;
        } else if (world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)(z + 1.0))).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("forge:farmland")))) {
            growth_speed += 0.25;
        }
        property = world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("moisture");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip23 = (IntegerProperty)property;
            n4 = (Integer)world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)(z - 1.0))).getValue((Property)_getip23);
        } else {
            n4 = -1;
        }
        if (n4 == 7) {
            growth_speed += 0.75;
        } else if (world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)(z - 1.0))).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("forge:farmland")))) {
            growth_speed += 0.25;
        }
        property = world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("moisture");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip27 = (IntegerProperty)property;
            n3 = (Integer)world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)(z - 1.0))).getValue((Property)_getip27);
        } else {
            n3 = -1;
        }
        if (n3 == 7) {
            growth_speed += 0.75;
        } else if (world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)(z - 1.0))).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("forge:farmland")))) {
            growth_speed += 0.25;
        }
        property = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("moisture");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip31 = (IntegerProperty)property;
            n2 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z - 1.0))).getValue((Property)_getip31);
        } else {
            n2 = -1;
        }
        if (n2 == 7) {
            growth_speed += 0.75;
        } else if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z - 1.0))).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("forge:farmland")))) {
            growth_speed += 0.25;
        }
        property = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("moisture");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip35 = (IntegerProperty)property;
            n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).getValue((Property)_getip35);
        } else {
            n = -1;
        }
        if (n == 7) {
            growth_speed += 0.75;
        } else if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("forge:farmland")))) {
            growth_speed += 0.25;
        }
        if (world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)(z + 1.0))).getBlock() == blockstate.getBlock() || world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)(z - 1.0))).getBlock() == blockstate.getBlock() || world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)(z + 1.0))).getBlock() == blockstate.getBlock() || world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)(z - 1.0))).getBlock() == blockstate.getBlock() || world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock() == blockstate.getBlock() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock() == blockstate.getBlock() || world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).getBlock() == blockstate.getBlock() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock() == blockstate.getBlock() || world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock() == blockstate.getBlock() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).getBlock() == blockstate.getBlock() || world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).getBlock() == blockstate.getBlock() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).getBlock() == blockstate.getBlock()) {
            growth_speed /= 2.0;
        }
        return growth_speed;
    }
}

