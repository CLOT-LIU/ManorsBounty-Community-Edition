package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.ItemsFood;

public class RiceCropRightClickProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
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
        if (!itemStack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:tools/sickles")))) {
            ItemStack itemStack2;
            if (entity instanceof LivingEntity) {
                LivingEntity _livEnt = (LivingEntity)entity;
                itemStack2 = _livEnt.getOffhandItem();
            } else {
                itemStack2 = ItemStack.EMPTY;
            }
            if (!itemStack2.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:tools/sickles")))) {
                String string;
                Property _getip7;
                String string2;
                Property property = blockstate.getBlock().getStateDefinition().getProperty("half");
                if (property instanceof EnumProperty) {
                    EnumProperty _getep5 = (EnumProperty)property;
                    string2 = blockstate.getValue((Property)_getep5).toString();
                } else {
                    string2 = "";
                }
                if (string2.equals("lower")) {
                    int n;
                    Property property2 = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property2 instanceof IntegerProperty) {
                        _getip7 = (IntegerProperty)property2;
                        n = (Integer)blockstate.getValue(_getip7);
                    } else {
                        n = -1;
                    }
                    if (n == 7) {
                        IntegerProperty _integerProp;
                        int _value = 5;
                        BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        BlockState _bs = world.getBlockState(_pos);
                        Property property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                        _value = 5;
                        _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property3 = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                        _value = 10;
                        _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                        _value = 5;
                        _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property3 = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                        drop_item = new ItemStack((ItemLike)ItemsFood.RICE_PANICLE.get()).copy();
                        drop_item.setCount(Mth.nextInt((RandomSource)RandomSource.create(), (int)3, (int)4));
                        if (world instanceof ServerLevel) {
                            ServerLevel _level = (ServerLevel)world;
                            ItemEntity entityToSpawn = new ItemEntity((Level)_level, x + 0.5, y, z + 0.5, drop_item);
                            entityToSpawn.setPickUpDelay(10);
                            _level.addFreshEntity(entityToSpawn);
                        }
                        if (world instanceof Level) {
                            Level _level = (Level)world;
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.sweet_berry_bush.pick_berries")), SoundSource.BLOCKS, 1.0f, 1.0f);
                            } else {
                                _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.sweet_berry_bush.pick_berries")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                            }
                        }
                        return InteractionResult.SUCCESS;
                    }
                    return InteractionResult.PASS;
                }
                _getip7 = blockstate.getBlock().getStateDefinition().getProperty("half");
                if (_getip7 instanceof EnumProperty) {
                    EnumProperty _getep19 = (EnumProperty)_getip7;
                    string = blockstate.getValue((Property)_getep19).toString();
                } else {
                    string = "";
                }
                if (string.equals("upper")) {
                    int n;
                    Property _level = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                    if (_level instanceof IntegerProperty) {
                        IntegerProperty _getip21 = (IntegerProperty)_level;
                        n = (Integer)blockstate.getValue((Property)_getip21);
                    } else {
                        n = -1;
                    }
                    if (n == 12) {
                        IntegerProperty _integerProp;
                        int _value = 10;
                        BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        BlockState _bs = world.getBlockState(_pos);
                        Property property4 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property4 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property4).getPossibleValues().contains(_value)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                        _value = 5;
                        _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        property4 = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property4 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property4).getPossibleValues().contains(_value)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                        _value = 5;
                        _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property4 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property4 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property4).getPossibleValues().contains(_value)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                        _value = 5;
                        _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)z);
                        _bs = world.getBlockState(_pos);
                        property4 = _bs.getBlock().getStateDefinition().getProperty("age");
                        if (property4 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property4).getPossibleValues().contains(_value)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                        drop_item = new ItemStack((ItemLike)ItemsFood.RICE_PANICLE.get()).copy();
                        drop_item.setCount(Mth.nextInt((RandomSource)RandomSource.create(), (int)3, (int)4));
                        if (world instanceof ServerLevel) {
                            ServerLevel _level2 = (ServerLevel)world;
                            ItemEntity entityToSpawn = new ItemEntity((Level)_level2, x + 0.5, y, z + 0.5, drop_item);
                            entityToSpawn.setPickUpDelay(10);
                            _level2.addFreshEntity(entityToSpawn);
                        }
                        if (world instanceof Level) {
                            Level _level3 = (Level)world;
                            if (!_level3.isClientSide()) {
                                _level3.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.sweet_berry_bush.pick_berries")), SoundSource.BLOCKS, 1.0f, 1.0f);
                            } else {
                                _level3.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.sweet_berry_bush.pick_berries")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                            }
                        }
                        return InteractionResult.SUCCESS;
                    }
                    return InteractionResult.PASS;
                }
            }
        }
        return InteractionResult.PASS;
    }
}

