package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.procedures.EggHatchingProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.registries.ForgeRegistries;

public class EggIncubatorTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        if (!EggIncubatorTickProcedure.getBlockNBTString(world, BlockPos.containing((double)x, (double)y, (double)z), "egg_type_1").equals("")) {
            int n;
            Property property = blockstate.getBlock().getStateDefinition().getProperty("hatch");
            if (property instanceof IntegerProperty) {
                IntegerProperty _getip2 = (IntegerProperty)property;
                n = (Integer)blockstate.getValue((Property)_getip2);
            } else {
                n = -1;
            }
            if (n < 2) {
                IntegerProperty _integerProp;
                int n2;
                Property property2 = blockstate.getBlock().getStateDefinition().getProperty("hatch");
                if (property2 instanceof IntegerProperty) {
                    IntegerProperty _getip4 = (IntegerProperty)property2;
                    n2 = (Integer)blockstate.getValue((Property)_getip4);
                } else {
                    n2 = -1;
                }
                int _value = n2 + 1;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property property3 = _bs.getBlock().getStateDefinition().getProperty("hatch");
                if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
                if (!world.isClientSide() && world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)(x + 0.5), (double)(y + 1.05), (double)(z + 0.5)), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.turtle.egg_crack")), SoundSource.BLOCKS, 1.0f, 1.0f);
                    } else {
                        _level.playLocalSound(x + 0.5, y + 1.05, z + 0.5, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.turtle.egg_crack")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                    }
                }
            } else {
                BlockEntity _be;
                BlockEntity _ent;
                IntegerProperty _integerProp;
                if (EggIncubatorTickProcedure.getBlockNBTString(world, BlockPos.containing((double)x, (double)y, (double)z), "egg_type_2").equals("") && EggIncubatorTickProcedure.getBlockNBTString(world, BlockPos.containing((double)x, (double)y, (double)z), "egg_type_3").equals("")) {
                    EggHatchingProcedure.execute(world, x, y, z, 0.5, 0.5, EggIncubatorTickProcedure.getBlockNBTString(world, BlockPos.containing((double)x, (double)y, (double)z), "egg_type_1"));
                } else if (EggIncubatorTickProcedure.getBlockNBTString(world, BlockPos.containing((double)x, (double)y, (double)z), "egg_type_3").equals("")) {
                    EggHatchingProcedure.execute(world, x, y, z, 0.375, 0.375, EggIncubatorTickProcedure.getBlockNBTString(world, BlockPos.containing((double)x, (double)y, (double)z), "egg_type_1"));
                    EggHatchingProcedure.execute(world, x, y, z, 0.6686, 0.625, EggIncubatorTickProcedure.getBlockNBTString(world, BlockPos.containing((double)x, (double)y, (double)z), "egg_type_2"));
                } else {
                    EggHatchingProcedure.execute(world, x, y, z, 0.5, 0.3125, EggIncubatorTickProcedure.getBlockNBTString(world, BlockPos.containing((double)x, (double)y, (double)z), "egg_type_1"));
                    EggHatchingProcedure.execute(world, x, y, z, 0.6875, 0.5829, EggIncubatorTickProcedure.getBlockNBTString(world, BlockPos.containing((double)x, (double)y, (double)z), "egg_type_2"));
                    EggHatchingProcedure.execute(world, x, y, z, 0.375, 0.6445, EggIncubatorTickProcedure.getBlockNBTString(world, BlockPos.containing((double)x, (double)y, (double)z), "egg_type_3"));
                }
                int _value = 0;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property property4 = _bs.getBlock().getStateDefinition().getProperty("hatch");
                if (property4 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property4).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
                if (!world.isClientSide()) {
                    BlockPos _bp = BlockPos.containing((double)x, (double)y, (double)z);
                    BlockEntity _blockEntity = world.getBlockEntity(_bp);
                    _bs = world.getBlockState(_bp);
                    if (_blockEntity != null) {
                        _blockEntity.getPersistentData().putString("egg_type_1", "");
                        _blockEntity.getPersistentData().putString("egg_type_2", "");
                        _blockEntity.getPersistentData().putString("egg_type_3", "");
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        _level.sendBlockUpdated(_bp, _bs, _bs, 3);
                    }
                }
                if ((_ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                    boolean _slotid = false;
                    boolean _amount = true;
                    _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                        if (capability instanceof IItemHandlerModifiable) {
                            ItemStack _stk = capability.getStackInSlot(0).copy();
                            _stk.shrink(1);
                            ((IItemHandlerModifiable)capability).setStackInSlot(0, _stk);
                        }
                    });
                }
                if ((_ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                    boolean _slotid = true;
                    boolean _amount = true;
                    _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                        if (capability instanceof IItemHandlerModifiable) {
                            ItemStack _stk = capability.getStackInSlot(1).copy();
                            _stk.shrink(1);
                            ((IItemHandlerModifiable)capability).setStackInSlot(1, _stk);
                        }
                    });
                }
                if ((_ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                    int _slotid = 2;
                    boolean _amount = true;
                    _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                        if (capability instanceof IItemHandlerModifiable) {
                            ItemStack _stk = capability.getStackInSlot(2).copy();
                            _stk.shrink(1);
                            ((IItemHandlerModifiable)capability).setStackInSlot(2, _stk);
                        }
                    });
                }
                if (!world.isClientSide() && world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)(x + 0.5), (double)(y + 1.05), (double)(z + 0.5)), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.turtle.egg_hatch")), SoundSource.BLOCKS, 1.0f, 1.0f);
                    } else {
                        _level.playLocalSound(x + 0.5, y + 1.05, z + 0.5, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.turtle.egg_hatch")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                    }
                }
                if ((_be = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                    _be.setChanged();
                }
            }
        }
    }

    private static String getBlockNBTString(LevelAccessor world, BlockPos pos, String tag) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (blockEntity != null) {
            return blockEntity.getPersistentData().getString(tag);
        }
        return "";
    }
}

