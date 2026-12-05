package com.besson.manors_bounty.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Map;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.ItemsPlain;

public class GrapeCropRightClickProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        int n;
        BlockPos _bp;
        int n2;
        Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip1 = (IntegerProperty)property;
            n2 = (Integer)blockstate.getValue((Property)_getip1);
        } else {
            n2 = -1;
        }
        if (n2 == 2) {
            IntegerProperty _integerProp;
            _bp = BlockPos.containing((double)x, (double)y, (double)z);
            BlockState _bs = Blocks.AIR.defaultBlockState();
            BlockState _bso = world.getBlockState(_bp);
            for (Map.Entry entry2 : _bso.getValues().entrySet()) {
                Property _property = _bs.getBlock().getStateDefinition().getProperty(((Property)entry2.getKey()).getName());
                if (_property == null || _bs.getValue(_property) == null) continue;
                try {
                    _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry2.getValue());
                }
                catch (Exception exception) {}
            }
            world.setBlock(_bp, _bs, 3);
            int _value = 1;
            BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
            BlockState _bs2 = world.getBlockState(_pos);
            Property _blockstateProp = _bs2.getBlock().getStateDefinition().getProperty("blockstate");
            if (_blockstateProp instanceof IntegerProperty && (_integerProp = (IntegerProperty)_blockstateProp).getPossibleValues().contains(_value)) {
                world.setBlock(_pos, (BlockState)_bs2.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
            }
            if (world instanceof ServerLevel) {
                ServerLevel _level = (ServerLevel)world;
                ItemEntity entityToSpawn = new ItemEntity((Level)_level, x + 0.5, y, z + 0.5, new ItemStack((ItemLike)ItemsPlain.GRAPE.get()));
                entityToSpawn.setPickUpDelay(10);
                _level.addFreshEntity(entityToSpawn);
            }
            if (!world.isClientSide() && world instanceof Level) {
                Level _level = (Level)world;
                if (!_level.isClientSide()) {
                    _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.sweet_berry_bush.pick_berries")), SoundSource.BLOCKS, 1.0f, 1.0f);
                } else {
                    _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.sweet_berry_bush.pick_berries")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                }
            }
            return InteractionResult.SUCCESS;
        }
        Property _level = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
        if (_level instanceof IntegerProperty) {
            IntegerProperty _getip9 = (IntegerProperty)_level;
            n = (Integer)blockstate.getValue((Property)_getip9);
        } else {
            n = -1;
        }
        if (n == 3) {
            _bp = BlockPos.containing((double)x, (double)y, (double)z);
            BlockState _bs = Blocks.AIR.defaultBlockState();
            BlockState _bso = world.getBlockState(_bp);
            UnmodifiableIterator _integerProp = _bso.getValues().entrySet().iterator();
            while (_integerProp.hasNext()) {
                Map.Entry entry = (Map.Entry)_integerProp.next();
                Property _property = _bs.getBlock().getStateDefinition().getProperty(((Property)entry.getKey()).getName());
                if (_property == null || _bs.getValue(_property) == null) continue;
                try {
                    _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                }
                catch (Exception exception) {}
            }
            world.setBlock(_bp, _bs, 3);
            int _value = 1;
            BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
            BlockState _bs3 = world.getBlockState(_pos);
            Property property2 = _bs3.getBlock().getStateDefinition().getProperty("blockstate");
            IntegerProperty _integerProp2;
            if (property2 instanceof IntegerProperty && (_integerProp2 = (IntegerProperty)property2).getPossibleValues().contains(_value)) {
                world.setBlock(_pos, (BlockState)_bs3.setValue((Property)_integerProp2, Integer.valueOf(_value)), 3);
            }
            if (world instanceof ServerLevel) {
                ServerLevel _level2 = (ServerLevel)world;
                ItemEntity entityToSpawn = new ItemEntity((Level)_level2, x + 0.5, y, z + 0.5, new ItemStack((ItemLike)ItemsPlain.MUSCAT_GRAPE.get()));
                entityToSpawn.setPickUpDelay(10);
                _level2.addFreshEntity(entityToSpawn);
            }
            if (!world.isClientSide() && world instanceof Level) {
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

