package com.besson.manors_bounty.procedures;

import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.registries.ForgeRegistries;

public class EggIncubatorRightClickProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        block90: {
            ItemStack itemStack;
            block89: {
                BlockEntity _be;
                block93: {
                    ItemStack itemStack2;
                    block96: {
                        IntegerProperty _integerProp;
                        BlockState _bs;
                        LivingEntity _livEnt;
                        block94: {
                            ItemStack itemStack3;
                            block95: {
                                IntegerProperty _integerProp2;
                                BlockState _bs2;
                                LivingEntity _livEnt2;
                                block91: {
                                    ItemStack itemStack4;
                                    block92: {
                                        IntegerProperty _integerProp3;
                                        BlockState _bs3;
                                        LivingEntity _livEnt3;
                                        ItemStack itemStack5;
                                        ItemStack itemStack6;
                                        if (entity == null) {
                                            return InteractionResult.PASS;
                                        }
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _livEnt4 = (LivingEntity)entity;
                                            itemStack6 = _livEnt4.getMainHandItem();
                                        } else {
                                            itemStack6 = ItemStack.EMPTY;
                                        }
                                        if (itemStack6.getItem() == ItemStack.EMPTY.getItem()) break block89;
                                        if (entity instanceof LivingEntity) {
                                            LivingEntity _livEnt5 = (LivingEntity)entity;
                                            itemStack5 = _livEnt5.getMainHandItem();
                                        } else {
                                            itemStack5 = ItemStack.EMPTY;
                                        }
                                        if (!itemStack5.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:hatchable_eggs"))) || EggIncubatorRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() != ItemStack.EMPTY.getItem()) break block90;
                                        if (EggIncubatorRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem() != ItemStack.EMPTY.getItem()) break block91;
                                        BlockEntity _ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                                        if (_ent != null) {
                                            ItemStack itemStack7;
                                            boolean _slotid = false;
                                            if (entity instanceof LivingEntity) {
                                                _livEnt3 = (LivingEntity)entity;
                                                itemStack7 = _livEnt3.getMainHandItem();
                                            } else {
                                                itemStack7 = ItemStack.EMPTY;
                                            }
                                            ItemStack _setstack = itemStack7.copy();
                                            _setstack.setCount(1);
                                            _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                                                if (capability instanceof IItemHandlerModifiable) {
                                                    ((IItemHandlerModifiable)capability).setStackInSlot(0, _setstack);
                                                }
                                            });
                                        }
                                        if (!world.isClientSide()) {
                                            BlockPos _bp = BlockPos.containing((double)x, (double)y, (double)z);
                                            BlockEntity _blockEntity = world.getBlockEntity(_bp);
                                            _bs3 = world.getBlockState(_bp);
                                            if (_blockEntity != null) {
                                                ItemStack itemStack8;
                                                CompoundTag compoundTag = _blockEntity.getPersistentData();
                                                if (entity instanceof LivingEntity) {
                                                    _livEnt3 = (LivingEntity)entity;
                                                    itemStack8 = _livEnt3.getMainHandItem();
                                                } else {
                                                    itemStack8 = ItemStack.EMPTY;
                                                }
                                                compoundTag.putString("egg_type_1", ForgeRegistries.ITEMS.getKey(itemStack8.getItem()).toString());
                                            }
                                            if (world instanceof Level) {
                                                Level _level = (Level)world;
                                                _level.sendBlockUpdated(_bp, _bs3, _bs3, 3);
                                            }
                                        }
                                        int _value = 0;
                                        BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                                        _bs3 = world.getBlockState(_pos);
                                        Property property = _bs3.getBlock().getStateDefinition().getProperty("hatch");
                                        if (property instanceof IntegerProperty && (_integerProp3 = (IntegerProperty)property).getPossibleValues().contains(_value)) {
                                            world.setBlock(_pos, (BlockState)_bs3.setValue((Property)_integerProp3, Integer.valueOf(_value)), 3);
                                        }
                                        if (!world.isClientSide() && world instanceof Level) {
                                            Level _level = (Level)world;
                                            if (!_level.isClientSide()) {
                                                _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                                            } else {
                                                _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                                            }
                                        }
                                        if (!(entity instanceof Player)) break block92;
                                        Player _plr = (Player)entity;
                                        if (_plr.getAbilities().instabuild) break block93;
                                    }
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _livEnt6 = (LivingEntity)entity;
                                        itemStack4 = _livEnt6.getMainHandItem();
                                    } else {
                                        itemStack4 = ItemStack.EMPTY;
                                    }
                                    itemStack4.shrink(1);
                                    break block93;
                                }
                                if (EggIncubatorRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem() != ItemStack.EMPTY.getItem()) break block94;
                                BlockEntity _ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                                if (_ent != null) {
                                    ItemStack itemStack9;
                                    boolean _slotid = true;
                                    if (entity instanceof LivingEntity) {
                                        _livEnt2 = (LivingEntity)entity;
                                        itemStack9 = _livEnt2.getMainHandItem();
                                    } else {
                                        itemStack9 = ItemStack.EMPTY;
                                    }
                                    ItemStack _setstack = itemStack9.copy();
                                    _setstack.setCount(1);
                                    _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                                        if (capability instanceof IItemHandlerModifiable) {
                                            ((IItemHandlerModifiable)capability).setStackInSlot(1, _setstack);
                                        }
                                    });
                                }
                                if (!world.isClientSide()) {
                                    BlockPos _bp = BlockPos.containing((double)x, (double)y, (double)z);
                                    BlockEntity _blockEntity = world.getBlockEntity(_bp);
                                    _bs2 = world.getBlockState(_bp);
                                    if (_blockEntity != null) {
                                        ItemStack itemStack10;
                                        CompoundTag compoundTag = _blockEntity.getPersistentData();
                                        if (entity instanceof LivingEntity) {
                                            _livEnt2 = (LivingEntity)entity;
                                            itemStack10 = _livEnt2.getMainHandItem();
                                        } else {
                                            itemStack10 = ItemStack.EMPTY;
                                        }
                                        compoundTag.putString("egg_type_2", ForgeRegistries.ITEMS.getKey(itemStack10.getItem()).toString());
                                    }
                                    if (world instanceof Level) {
                                        Level _level = (Level)world;
                                        _level.sendBlockUpdated(_bp, _bs2, _bs2, 3);
                                    }
                                }
                                int _value = 0;
                                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                                _bs2 = world.getBlockState(_pos);
                                Property property = _bs2.getBlock().getStateDefinition().getProperty("hatch");
                                if (property instanceof IntegerProperty && (_integerProp2 = (IntegerProperty)property).getPossibleValues().contains(_value)) {
                                    world.setBlock(_pos, (BlockState)_bs2.setValue((Property)_integerProp2, Integer.valueOf(_value)), 3);
                                }
                                if (!world.isClientSide() && world instanceof Level) {
                                    Level _level = (Level)world;
                                    if (!_level.isClientSide()) {
                                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                                    } else {
                                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                                    }
                                }
                                if (!(entity instanceof Player)) break block95;
                                Player _plr = (Player)entity;
                                if (_plr.getAbilities().instabuild) break block93;
                            }
                            if (entity instanceof LivingEntity) {
                                LivingEntity _livEnt7 = (LivingEntity)entity;
                                itemStack3 = _livEnt7.getMainHandItem();
                            } else {
                                itemStack3 = ItemStack.EMPTY;
                            }
                            itemStack3.shrink(1);
                            break block93;
                        }
                        if (EggIncubatorRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() != ItemStack.EMPTY.getItem()) break block93;
                        BlockEntity _ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                        if (_ent != null) {
                            ItemStack itemStack11;
                            int _slotid = 2;
                            if (entity instanceof LivingEntity) {
                                _livEnt = (LivingEntity)entity;
                                itemStack11 = _livEnt.getMainHandItem();
                            } else {
                                itemStack11 = ItemStack.EMPTY;
                            }
                            ItemStack _setstack = itemStack11.copy();
                            _setstack.setCount(1);
                            _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                                if (capability instanceof IItemHandlerModifiable) {
                                    ((IItemHandlerModifiable)capability).setStackInSlot(2, _setstack);
                                }
                            });
                        }
                        if (!world.isClientSide()) {
                            BlockPos _bp = BlockPos.containing((double)x, (double)y, (double)z);
                            BlockEntity _blockEntity = world.getBlockEntity(_bp);
                            _bs = world.getBlockState(_bp);
                            if (_blockEntity != null) {
                                ItemStack itemStack12;
                                CompoundTag compoundTag = _blockEntity.getPersistentData();
                                if (entity instanceof LivingEntity) {
                                    _livEnt = (LivingEntity)entity;
                                    itemStack12 = _livEnt.getMainHandItem();
                                } else {
                                    itemStack12 = ItemStack.EMPTY;
                                }
                                compoundTag.putString("egg_type_3", ForgeRegistries.ITEMS.getKey(itemStack12.getItem()).toString());
                            }
                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                _level.sendBlockUpdated(_bp, _bs, _bs, 3);
                            }
                        }
                        int _value = 0;
                        BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        _bs = world.getBlockState(_pos);
                        Property property = _bs.getBlock().getStateDefinition().getProperty("hatch");
                        if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                        if (!world.isClientSide() && world instanceof Level) {
                            Level _level = (Level)world;
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                            } else {
                                _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                            }
                        }
                        if (!(entity instanceof Player)) break block96;
                        Player _plr = (Player)entity;
                        if (_plr.getAbilities().instabuild) break block93;
                    }
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        itemStack2 = _livEnt.getMainHandItem();
                    } else {
                        itemStack2 = ItemStack.EMPTY;
                    }
                    itemStack2.shrink(1);
                }
                if ((_be = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                    _be.setChanged();
                }
                return InteractionResult.SUCCESS;
            }
            if (entity instanceof LivingEntity) {
                LivingEntity _livEnt = (LivingEntity)entity;
                itemStack = _livEnt.getMainHandItem();
            } else {
                itemStack = ItemStack.EMPTY;
            }
            if (itemStack.getItem() == ItemStack.EMPTY.getItem()) {
                if (EggIncubatorRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = EggIncubatorRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().copy();
                        _setstack.setCount(1);
                        ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
                    }
                    if (!world.isClientSide()) {
                        BlockPos _bp = BlockPos.containing((double)x, (double)y, (double)z);
                        BlockEntity _blockEntity = world.getBlockEntity(_bp);
                        BlockState _bs = world.getBlockState(_bp);
                        if (_blockEntity != null) {
                            _blockEntity.getPersistentData().putString("egg_type_3", "");
                        }
                        if (world instanceof Level) {
                            Level _level = (Level)world;
                            _level.sendBlockUpdated(_bp, _bs, _bs, 3);
                        }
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
                    if ((_be = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                        _be.setChanged();
                    }
                    if (!world.isClientSide() && world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                        }
                    }
                    return InteractionResult.SUCCESS;
                }
                if (EggIncubatorRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = EggIncubatorRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().copy();
                        _setstack.setCount(1);
                        ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
                    }
                    if (!world.isClientSide()) {
                        BlockPos _bp = BlockPos.containing((double)x, (double)y, (double)z);
                        BlockEntity _blockEntity = world.getBlockEntity(_bp);
                        BlockState _bs = world.getBlockState(_bp);
                        if (_blockEntity != null) {
                            _blockEntity.getPersistentData().putString("egg_type_2", "");
                        }
                        if (world instanceof Level) {
                            Level _level = (Level)world;
                            _level.sendBlockUpdated(_bp, _bs, _bs, 3);
                        }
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
                    if ((_be = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                        _be.setChanged();
                    }
                    if (!world.isClientSide() && world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                        }
                    }
                    return InteractionResult.SUCCESS;
                }
                if (EggIncubatorRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = EggIncubatorRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().copy();
                        _setstack.setCount(1);
                        ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
                    }
                    if (!world.isClientSide()) {
                        BlockPos _bp = BlockPos.containing((double)x, (double)y, (double)z);
                        BlockEntity _blockEntity = world.getBlockEntity(_bp);
                        BlockState _bs = world.getBlockState(_bp);
                        if (_blockEntity != null) {
                            _blockEntity.getPersistentData().putString("egg_type_1", "");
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
                    if ((_be = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                        _be.setChanged();
                    }
                    if (!world.isClientSide() && world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                        }
                    }
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.PASS;
    }

    private static ItemStack itemFromBlockInventory(LevelAccessor level, BlockPos pos, int slot) {
        AtomicReference<ItemStack> result = new AtomicReference<ItemStack>(ItemStack.EMPTY);
        BlockEntity entity = level.getBlockEntity(pos);
        if (entity != null) {
            entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> result.set(capability.getStackInSlot(slot)));
        }
        return result.get();
    }
}

