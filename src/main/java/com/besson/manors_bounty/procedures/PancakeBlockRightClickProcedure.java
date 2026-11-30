package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.registries.ForgeRegistries;

public class PancakeBlockRightClickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
        block26: {
            int n;
            Property _player2;
            block29: {
                int n2;
                block27: {
                    ItemStack itemStack;
                    block28: {
                        IntegerProperty _integerProp;
                        int n3;
                        ItemStack itemStack2;
                        if (entity == null) {
                            return;
                        }
                        if (entity.isShiftKeyDown()) break block26;
                        if (entity instanceof LivingEntity) {
                            LivingEntity _livEnt = (LivingEntity)entity;
                            itemStack2 = _livEnt.getMainHandItem();
                        } else {
                            itemStack2 = ItemStack.EMPTY;
                        }
                        if (itemStack2.getItem() != Items.HONEY_BOTTLE) break block27;
                        Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property instanceof IntegerProperty) {
                            IntegerProperty _getip4 = (IntegerProperty)property;
                            n3 = (Integer)blockstate.getValue((Property)_getip4);
                        } else {
                            n3 = -1;
                        }
                        if (n3 != 0) break block27;
                        int _value = 1;
                        BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                        BlockState _bs = world.getBlockState(_pos);
                        Property property2 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                        if (property2 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property2).getPossibleValues().contains(_value)) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                        if (world instanceof Level) {
                            Level _level = (Level)world;
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.honeycomb.wax_on")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                            } else {
                                _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.honeycomb.wax_on")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                            }
                        }
                        if (!(entity instanceof Player)) break block28;
                        Player _plr = (Player)entity;
                        if (_plr.getAbilities().instabuild) break block26;
                    }
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        itemStack = _livEnt.getMainHandItem();
                    } else {
                        itemStack = ItemStack.EMPTY;
                    }
                    itemStack.shrink(1);
                    if (entity instanceof Player) {
                        Player _player3 = (Player)entity;
                        ItemStack _setstack = new ItemStack((ItemLike)Items.GLASS_BOTTLE).copy();
                        _setstack.setCount(1);
                        ItemHandlerHelper.giveItemToPlayer((Player)_player3, (ItemStack)_setstack);
                    }
                    break block26;
                }
                if (entity instanceof Player) {
                    Player _plr = (Player)entity;
                    n2 = _plr.getFoodData().getFoodLevel();
                } else {
                    n2 = 0;
                }
                if (n2 < 20) break block29;
                if (!(entity instanceof Player)) break block26;
                Player _plr = (Player)entity;
                if (!_plr.getAbilities().instabuild) break block26;
            }
            Property _player2Prop = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
            if (_player2Prop instanceof IntegerProperty) {
                IntegerProperty _getip14 = (IntegerProperty)_player2Prop;
                n = (Integer)blockstate.getValue((Property)_getip14);
            } else {
                n = -1;
            }
            if (n == 0) {
                if (entity instanceof Player) {
                    Player player = (Player)entity;
                    player.getFoodData().eat(6, 0.6f);
                }
            } else if (entity instanceof Player) {
                Player player = (Player)entity;
                player.getFoodData().eat(6, 0.8f);
            }
            world.destroyBlock(BlockPos.containing((double)x, (double)y, (double)z), false);
        }
    }
}

