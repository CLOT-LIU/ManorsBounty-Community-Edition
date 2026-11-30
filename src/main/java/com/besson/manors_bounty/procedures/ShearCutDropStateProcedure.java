package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;

public class ShearCutDropStateProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity, ItemStack drop_itemstack, double drop_max, double drop_min) {
        ItemStack itemStack;
        if (entity == null) {
            return InteractionResult.PASS;
        }
        ItemStack drop_item = ItemStack.EMPTY;
        if (entity instanceof LivingEntity) {
            LivingEntity _livEnt = (LivingEntity)entity;
            itemStack = _livEnt.getMainHandItem();
        } else {
            itemStack = ItemStack.EMPTY;
        }
        if (itemStack.getItem() == Items.SHEARS) {
            int n;
            Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
            if (property instanceof IntegerProperty) {
                IntegerProperty _getip3 = (IntegerProperty)property;
                n = (Integer)blockstate.getValue((Property)_getip3);
            } else {
                n = -1;
            }
            if (n > 0) {
                int n2;
                IntegerProperty _integerProp;
                int n3;
                Property property2 = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                if (property2 instanceof IntegerProperty) {
                    IntegerProperty _getip5 = (IntegerProperty)property2;
                    n3 = (Integer)blockstate.getValue((Property)_getip5);
                } else {
                    n3 = -1;
                }
                int _value = n3 - 1;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
                Property _ageProp1 = blockstate.getBlock().getStateDefinition().getProperty("age");
                if (_ageProp1 instanceof IntegerProperty) {
                    IntegerProperty _getip8 = (IntegerProperty)_ageProp1;
                    n2 = (Integer)blockstate.getValue((Property)_getip8);
                } else {
                    n2 = -1;
                }
                _value = n2 - 1;
                _pos = BlockPos.containing((double)x, (double)y, (double)z);
                _bs = world.getBlockState(_pos);
                property3 = _bs.getBlock().getStateDefinition().getProperty("age");
                if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
                drop_item = drop_itemstack.copy();
                drop_item.setCount(Mth.nextInt((RandomSource)RandomSource.create(), (int)((int)drop_min), (int)((int)drop_max)));
                if (world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    ItemEntity entityToSpawn = new ItemEntity((Level)_level, x + 0.5, y, z + 0.5, drop_item);
                    entityToSpawn.setPickUpDelay(10);
                    _level.addFreshEntity(entityToSpawn);
                }
                if (world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.sheep.shear")), SoundSource.BLOCKS, 1.0f, 1.0f);
                    } else {
                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.sheep.shear")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                    }
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }
}

