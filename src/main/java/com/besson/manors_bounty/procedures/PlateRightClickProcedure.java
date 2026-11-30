package com.besson.manors_bounty.procedures;

import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.registries.ForgeRegistries;

public class PlateRightClickProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
        Level _level;
        block83: {
            ItemStack itemStack;
            block81: {
                BlockEntity _be;
                block86: {
                    ItemStack itemStack2;
                    block91: {
                        Player _plr;
                        BlockEntity _ent;
                        block89: {
                            ItemStack itemStack3;
                            block90: {
                                block87: {
                                    ItemStack itemStack4;
                                    block88: {
                                        block84: {
                                            ItemStack itemStack5;
                                            block85: {
                                                block82: {
                                                    ItemStack itemStack6;
                                                    ItemStack itemStack7;
                                                    ItemStack itemStack8;
                                                    if (entity == null) {
                                                        return InteractionResult.PASS;
                                                    }
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _livEnt = (LivingEntity)entity;
                                                        itemStack8 = _livEnt.getMainHandItem();
                                                    } else {
                                                        itemStack8 = ItemStack.EMPTY;
                                                    }
                                                    if (itemStack8.getItem() == ItemStack.EMPTY.getItem()) break block81;
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _livEnt = (LivingEntity)entity;
                                                        itemStack7 = _livEnt.getMainHandItem();
                                                    } else {
                                                        itemStack7 = ItemStack.EMPTY;
                                                    }
                                                    if (itemStack7.getUseAnimation() == UseAnim.EAT) break block82;
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _livEnt = (LivingEntity)entity;
                                                        itemStack6 = _livEnt.getMainHandItem();
                                                    } else {
                                                        itemStack6 = ItemStack.EMPTY;
                                                    }
                                                    if (!itemStack6.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:can_place_on_plate")))) break block83;
                                                }
                                                if (PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().getItem() != ItemStack.EMPTY.getItem()) break block83;
                                                if (PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem() != ItemStack.EMPTY.getItem()) break block84;
                                                _ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                                                if (_ent != null) {
                                                    ItemStack itemStack9;
                                                    boolean _slotid = false;
                                                    if (entity instanceof LivingEntity) {
                                                        LivingEntity _livEnt = (LivingEntity)entity;
                                                        itemStack9 = _livEnt.getMainHandItem();
                                                    } else {
                                                        itemStack9 = ItemStack.EMPTY;
                                                    }
                                                    ItemStack _setstack = itemStack9.copy();
                                                    _setstack.setCount(1);
                                                    _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                                                        if (capability instanceof IItemHandlerModifiable) {
                                                            ((IItemHandlerModifiable)capability).setStackInSlot(0, _setstack);
                                                        }
                                                    });
                                                }
                                                if (!world.isClientSide() && world instanceof Level) {
                                                    _level = (Level)world;
                                                    if (!_level.isClientSide()) {
                                                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                                                    } else {
                                                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                                                    }
                                                }
                                                if (!(entity instanceof Player)) break block85;
                                                _plr = (Player)entity;
                                                if (_plr.getAbilities().instabuild) break block86;
                                            }
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _livEnt = (LivingEntity)entity;
                                                itemStack5 = _livEnt.getMainHandItem();
                                            } else {
                                                itemStack5 = ItemStack.EMPTY;
                                            }
                                            itemStack5.shrink(1);
                                            break block86;
                                        }
                                        if (PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem() != ItemStack.EMPTY.getItem()) break block87;
                                        _ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                                        if (_ent != null) {
                                            ItemStack itemStack10;
                                            boolean _slotid = true;
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _livEnt = (LivingEntity)entity;
                                                itemStack10 = _livEnt.getMainHandItem();
                                            } else {
                                                itemStack10 = ItemStack.EMPTY;
                                            }
                                            ItemStack _setstack = itemStack10.copy();
                                            _setstack.setCount(1);
                                            _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                                                if (capability instanceof IItemHandlerModifiable) {
                                                    ((IItemHandlerModifiable)capability).setStackInSlot(1, _setstack);
                                                }
                                            });
                                        }
                                        if (!world.isClientSide() && world instanceof Level) {
                                            _level = (Level)world;
                                            if (!_level.isClientSide()) {
                                                _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                                            } else {
                                                _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                                            }
                                        }
                                        if (!(entity instanceof Player)) break block88;
                                        _plr = (Player)entity;
                                        if (_plr.getAbilities().instabuild) break block86;
                                    }
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _livEnt = (LivingEntity)entity;
                                        itemStack4 = _livEnt.getMainHandItem();
                                    } else {
                                        itemStack4 = ItemStack.EMPTY;
                                    }
                                    itemStack4.shrink(1);
                                    break block86;
                                }
                                if (PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() != ItemStack.EMPTY.getItem()) break block89;
                                _ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                                if (_ent != null) {
                                    ItemStack itemStack11;
                                    int _slotid = 2;
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _livEnt = (LivingEntity)entity;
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
                                if (!world.isClientSide() && world instanceof Level) {
                                    _level = (Level)world;
                                    if (!_level.isClientSide()) {
                                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                                    } else {
                                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                                    }
                                }
                                if (!(entity instanceof Player)) break block90;
                                _plr = (Player)entity;
                                if (_plr.getAbilities().instabuild) break block86;
                            }
                            if (entity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)entity;
                                itemStack3 = _livEnt.getMainHandItem();
                            } else {
                                itemStack3 = ItemStack.EMPTY;
                            }
                            itemStack3.shrink(1);
                            break block86;
                        }
                        if (PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().getItem() != ItemStack.EMPTY.getItem()) break block86;
                        _ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                        if (_ent != null) {
                            ItemStack itemStack12;
                            int _slotid = 3;
                            if (entity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)entity;
                                itemStack12 = _livEnt.getMainHandItem();
                            } else {
                                itemStack12 = ItemStack.EMPTY;
                            }
                            ItemStack _setstack = itemStack12.copy();
                            _setstack.setCount(1);
                            _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                                if (capability instanceof IItemHandlerModifiable) {
                                    ((IItemHandlerModifiable)capability).setStackInSlot(3, _setstack);
                                }
                            });
                        }
                        if (!world.isClientSide() && world instanceof Level) {
                            _level = (Level)world;
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                            } else {
                                _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                            }
                        }
                        if (!(entity instanceof Player)) break block91;
                        _plr = (Player)entity;
                        if (_plr.getAbilities().instabuild) break block86;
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
                if (PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().copy();
                        _setstack.setCount(1);
                        ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
                    }
                    if ((_ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                        int _slotid = 3;
                        boolean _amount = true;
                        _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                            if (capability instanceof IItemHandlerModifiable) {
                                ItemStack _stk = capability.getStackInSlot(3).copy();
                                _stk.shrink(1);
                                ((IItemHandlerModifiable)capability).setStackInSlot(3, _stk);
                            }
                        });
                    }
                    if ((_be = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                        _be.setChanged();
                    }
                    if (!world.isClientSide() && world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                        }
                    }
                    return InteractionResult.SUCCESS;
                }
                if (PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().copy();
                        _setstack.setCount(1);
                        ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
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
                        _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                        }
                    }
                    return InteractionResult.SUCCESS;
                }
                if (PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().copy();
                        _setstack.setCount(1);
                        ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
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
                        _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.remove_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                        }
                    }
                    return InteractionResult.SUCCESS;
                }
                if (PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = PlateRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().copy();
                        _setstack.setCount(1);
                        ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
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
                        _level = (Level)world;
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

