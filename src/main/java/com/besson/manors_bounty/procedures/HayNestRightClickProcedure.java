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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.registries.ForgeRegistries;

public class HayNestRightClickProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        Level _level;
        block119: {
            ItemStack itemStack;
            block118: {
                BlockEntity _be;
                block129: {
                    ItemStack itemStack2;
                    block132: {
                        Player _plr;
                        BlockEntity _ent;
                        block130: {
                            ItemStack itemStack3;
                            block131: {
                                block127: {
                                    ItemStack itemStack4;
                                    block128: {
                                        block120: {
                                            BlockEntity _be2;
                                            block123: {
                                                ItemStack itemStack5;
                                                block126: {
                                                    Player _plr2;
                                                    Level _level2;
                                                    BlockEntity _ent2;
                                                    block124: {
                                                        ItemStack itemStack6;
                                                        block125: {
                                                            block121: {
                                                                ItemStack itemStack7;
                                                                block122: {
                                                                    ItemStack itemStack8;
                                                                    ItemStack itemStack9;
                                                                    ItemStack itemStack10;
                                                                    if (entity == null) {
                                                                        return InteractionResult.PASS;
                                                                    }
                                                                    if (entity instanceof LivingEntity) {
                                                                        LivingEntity _livEnt = (LivingEntity)entity;
                                                                        itemStack10 = _livEnt.getMainHandItem();
                                                                    } else {
                                                                        itemStack10 = ItemStack.EMPTY;
                                                                    }
                                                                    if (itemStack10.getItem() == ItemStack.EMPTY.getItem()) break block118;
                                                                    if (entity instanceof LivingEntity) {
                                                                        LivingEntity _livEnt = (LivingEntity)entity;
                                                                        itemStack9 = _livEnt.getMainHandItem();
                                                                    } else {
                                                                        itemStack9 = ItemStack.EMPTY;
                                                                    }
                                                                    if (!itemStack9.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:can_place_on_nest")))) break block119;
                                                                    if (entity instanceof LivingEntity) {
                                                                        LivingEntity _livEnt = (LivingEntity)entity;
                                                                        itemStack8 = _livEnt.getMainHandItem();
                                                                    } else {
                                                                        itemStack8 = ItemStack.EMPTY;
                                                                    }
                                                                    if (!itemStack8.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("forge:feathers")))) break block120;
                                                                    if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 5).copy().getItem() != ItemStack.EMPTY.getItem()) break block119;
                                                                    if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().getItem() != ItemStack.EMPTY.getItem()) break block121;
                                                                    _ent2 = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                                                                    if (_ent2 != null) {
                                                                        ItemStack itemStack11;
                                                                        int _slotid = 3;
                                                                        if (entity instanceof LivingEntity) {
                                                                            LivingEntity _livEnt = (LivingEntity)entity;
                                                                            itemStack11 = _livEnt.getMainHandItem();
                                                                        } else {
                                                                            itemStack11 = ItemStack.EMPTY;
                                                                        }
                                                                        ItemStack _setstack = itemStack11.copy();
                                                                        _setstack.setCount(1);
                                                                        _ent2.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                                                                            if (capability instanceof IItemHandlerModifiable) {
                                                                                ((IItemHandlerModifiable)capability).setStackInSlot(3, _setstack);
                                                                            }
                                                                        });
                                                                    }
                                                                    if (!world.isClientSide() && world instanceof Level) {
                                                                        _level2 = (Level)world;
                                                                        if (!_level2.isClientSide()) {
                                                                            _level2.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                                                                        } else {
                                                                            _level2.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                                                                        }
                                                                    }
                                                                    if (!(entity instanceof Player)) break block122;
                                                                    _plr2 = (Player)entity;
                                                                    if (_plr2.getAbilities().instabuild) break block123;
                                                                }
                                                                if (entity instanceof LivingEntity) {
                                                                    LivingEntity _livEnt = (LivingEntity)entity;
                                                                    itemStack7 = _livEnt.getMainHandItem();
                                                                } else {
                                                                    itemStack7 = ItemStack.EMPTY;
                                                                }
                                                                itemStack7.shrink(1);
                                                                break block123;
                                                            }
                                                            if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 4).copy().getItem() != ItemStack.EMPTY.getItem()) break block124;
                                                            _ent2 = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                                                            if (_ent2 != null) {
                                                                ItemStack itemStack12;
                                                                int _slotid = 4;
                                                                if (entity instanceof LivingEntity) {
                                                                    LivingEntity _livEnt = (LivingEntity)entity;
                                                                    itemStack12 = _livEnt.getMainHandItem();
                                                                } else {
                                                                    itemStack12 = ItemStack.EMPTY;
                                                                }
                                                                ItemStack _setstack = itemStack12.copy();
                                                                _setstack.setCount(1);
                                                                _ent2.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                                                                    if (capability instanceof IItemHandlerModifiable) {
                                                                        ((IItemHandlerModifiable)capability).setStackInSlot(4, _setstack);
                                                                    }
                                                                });
                                                            }
                                                            if (!world.isClientSide() && world instanceof Level) {
                                                                _level2 = (Level)world;
                                                                if (!_level2.isClientSide()) {
                                                                    _level2.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                                                                } else {
                                                                    _level2.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                                                                }
                                                            }
                                                            if (!(entity instanceof Player)) break block125;
                                                            _plr2 = (Player)entity;
                                                            if (_plr2.getAbilities().instabuild) break block123;
                                                        }
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _livEnt = (LivingEntity)entity;
                                                            itemStack6 = _livEnt.getMainHandItem();
                                                        } else {
                                                            itemStack6 = ItemStack.EMPTY;
                                                        }
                                                        itemStack6.shrink(1);
                                                        break block123;
                                                    }
                                                    if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 5).copy().getItem() != ItemStack.EMPTY.getItem()) break block123;
                                                    _ent2 = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                                                    if (_ent2 != null) {
                                                        ItemStack itemStack13;
                                                        int _slotid = 5;
                                                        if (entity instanceof LivingEntity) {
                                                            LivingEntity _livEnt = (LivingEntity)entity;
                                                            itemStack13 = _livEnt.getMainHandItem();
                                                        } else {
                                                            itemStack13 = ItemStack.EMPTY;
                                                        }
                                                        ItemStack _setstack = itemStack13.copy();
                                                        _setstack.setCount(1);
                                                        _ent2.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                                                            if (capability instanceof IItemHandlerModifiable) {
                                                                ((IItemHandlerModifiable)capability).setStackInSlot(5, _setstack);
                                                            }
                                                        });
                                                    }
                                                    if (!world.isClientSide() && world instanceof Level) {
                                                        _level2 = (Level)world;
                                                        if (!_level2.isClientSide()) {
                                                            _level2.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f);
                                                        } else {
                                                            _level2.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item_frame.add_item")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                                                        }
                                                    }
                                                    if (!(entity instanceof Player)) break block126;
                                                    _plr2 = (Player)entity;
                                                    if (_plr2.getAbilities().instabuild) break block123;
                                                }
                                                if (entity instanceof LivingEntity) {
                                                    LivingEntity _livEnt = (LivingEntity)entity;
                                                    itemStack5 = _livEnt.getMainHandItem();
                                                } else {
                                                    itemStack5 = ItemStack.EMPTY;
                                                }
                                                itemStack5.shrink(1);
                                            }
                                            if ((_be2 = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                                                _be2.setChanged();
                                            }
                                            return InteractionResult.SUCCESS;
                                        }
                                        if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() != ItemStack.EMPTY.getItem()) break block119;
                                        if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem() != ItemStack.EMPTY.getItem()) break block127;
                                        _ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                                        if (_ent != null) {
                                            ItemStack itemStack14;
                                            boolean _slotid = false;
                                            if (entity instanceof LivingEntity) {
                                                LivingEntity _livEnt = (LivingEntity)entity;
                                                itemStack14 = _livEnt.getMainHandItem();
                                            } else {
                                                itemStack14 = ItemStack.EMPTY;
                                            }
                                            ItemStack _setstack = itemStack14.copy();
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
                                        if (!(entity instanceof Player)) break block128;
                                        _plr = (Player)entity;
                                        if (_plr.getAbilities().instabuild) break block129;
                                    }
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _livEnt = (LivingEntity)entity;
                                        itemStack4 = _livEnt.getMainHandItem();
                                    } else {
                                        itemStack4 = ItemStack.EMPTY;
                                    }
                                    itemStack4.shrink(1);
                                    break block129;
                                }
                                if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem() != ItemStack.EMPTY.getItem()) break block130;
                                _ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                                if (_ent != null) {
                                    ItemStack itemStack15;
                                    boolean _slotid = true;
                                    if (entity instanceof LivingEntity) {
                                        LivingEntity _livEnt = (LivingEntity)entity;
                                        itemStack15 = _livEnt.getMainHandItem();
                                    } else {
                                        itemStack15 = ItemStack.EMPTY;
                                    }
                                    ItemStack _setstack = itemStack15.copy();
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
                                if (!(entity instanceof Player)) break block131;
                                _plr = (Player)entity;
                                if (_plr.getAbilities().instabuild) break block129;
                            }
                            if (entity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)entity;
                                itemStack3 = _livEnt.getMainHandItem();
                            } else {
                                itemStack3 = ItemStack.EMPTY;
                            }
                            itemStack3.shrink(1);
                            break block129;
                        }
                        if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() != ItemStack.EMPTY.getItem()) break block129;
                        _ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z));
                        if (_ent != null) {
                            ItemStack itemStack16;
                            int _slotid = 2;
                            if (entity instanceof LivingEntity) {
                                LivingEntity _livEnt = (LivingEntity)entity;
                                itemStack16 = _livEnt.getMainHandItem();
                            } else {
                                itemStack16 = ItemStack.EMPTY;
                            }
                            ItemStack _setstack = itemStack16.copy();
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
                        if (!(entity instanceof Player)) break block132;
                        _plr = (Player)entity;
                        if (_plr.getAbilities().instabuild) break block129;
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
                if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().copy();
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
                if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().copy();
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
                if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().copy();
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
                if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 5).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 5).copy().copy();
                        _setstack.setCount(1);
                        ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
                    }
                    if ((_ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                        int _slotid = 5;
                        boolean _amount = true;
                        _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                            if (capability instanceof IItemHandlerModifiable) {
                                ItemStack _stk = capability.getStackInSlot(5).copy();
                                _stk.shrink(1);
                                ((IItemHandlerModifiable)capability).setStackInSlot(5, _stk);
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
                if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 4).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 4).copy().copy();
                        _setstack.setCount(1);
                        ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
                    }
                    if ((_ent = world.getBlockEntity(BlockPos.containing((double)x, (double)y, (double)z))) != null) {
                        int _slotid = 4;
                        boolean _amount = true;
                        _ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                            if (capability instanceof IItemHandlerModifiable) {
                                ItemStack _stk = capability.getStackInSlot(4).copy();
                                _stk.shrink(1);
                                ((IItemHandlerModifiable)capability).setStackInSlot(4, _stk);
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
                if (HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().getItem() != ItemStack.EMPTY.getItem()) {
                    BlockEntity _be;
                    BlockEntity _ent;
                    if (entity instanceof Player) {
                        Player _player = (Player)entity;
                        ItemStack _setstack = HayNestRightClickProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().copy();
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

