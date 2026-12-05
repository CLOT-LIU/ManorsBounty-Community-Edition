package com.besson.manors_bounty.procedures;

import java.util.Locale;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import com.besson.manors_bounty.procedures.FruitEffectUsingProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.ItemsFood;
import com.besson.manors_bounty.init.BlocksPart3;

public class PizzaRightClickProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
        Level _level;
        block37: {
            block39: {
                int n;
                block38: {
                    block36: {
                        ItemStack itemStack;
                        if (entity == null) {
                            return InteractionResult.PASS;
                        }
                        if (entity instanceof LivingEntity) {
                            LivingEntity _livEnt = (LivingEntity)entity;
                            itemStack = _livEnt.getMainHandItem();
                        } else {
                            itemStack = ItemStack.EMPTY;
                        }
                        if (!itemStack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("forge:tools/knives")))) break block36;
                        if (!entity.isShiftKeyDown()) {
                            int n2;
                            Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                            if (property instanceof IntegerProperty) {
                                IntegerProperty _getip4 = (IntegerProperty)property;
                                n2 = (Integer)blockstate.getValue((Property)_getip4);
                            } else {
                                n2 = -1;
                            }
                            if (n2 < 3) {
                                IntegerProperty _integerProp;
                                int n3;
                                Property property2 = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                                if (property2 instanceof IntegerProperty) {
                                    IntegerProperty _getip6 = (IntegerProperty)property2;
                                    n3 = (Integer)blockstate.getValue((Property)_getip6);
                                } else {
                                    n3 = -1;
                                }
                                int _value = n3 + 1;
                                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                                BlockState _bs = world.getBlockState(_pos);
                                Property property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                                if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                                }
                            } else {
                                world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), Blocks.AIR.defaultBlockState(), 3);
                            }
                            if (world instanceof Level) {
                                _level = (Level)world;
                                if (!_level.isClientSide()) {
                                    _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.sweet_berry_bush.pick_berries")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                                } else {
                                    _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.sweet_berry_bush.pick_berries")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                                }
                            }
                            if (world instanceof ServerLevel) {
                                _level = (ServerLevel)world;
                                ItemEntity entityToSpawn = new ItemEntity(_level, x + 0.5, y + 0.5, z + 0.5, new ItemStack((ItemLike)ForgeRegistries.ITEMS.getValue(ResourceLocation.parse((ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString() + "_slice").toLowerCase(Locale.ENGLISH)))));
                                entityToSpawn.setPickUpDelay(10);
                                _level.addFreshEntity(entityToSpawn);
                            }
                            return InteractionResult.SUCCESS;
                        }
                        break block37;
                    }
                    if (!(entity instanceof Player)) break block38;
                    Player _plr = (Player)entity;
                    if (_plr.getAbilities().instabuild) break block39;
                }
                if (entity instanceof Player) {
                    Player _plr = (Player)entity;
                    n = _plr.getFoodData().getFoodLevel();
                } else {
                    n = 0;
                }
                if (n >= 20) break block37;
            }
            if (!entity.isShiftKeyDown()) {
                int n;
                Property _bs = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                if (_bs instanceof IntegerProperty) {
                    IntegerProperty _getip19 = (IntegerProperty)_bs;
                    n = (Integer)blockstate.getValue((Property)_getip19);
                } else {
                    n = -1;
                }
                if (n < 3) {
                    IntegerProperty _integerProp;
                    int n4;
                    Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property instanceof IntegerProperty) {
                        IntegerProperty _getip21 = (IntegerProperty)property;
                        n4 = (Integer)blockstate.getValue((Property)_getip21);
                    } else {
                        n4 = -1;
                    }
                    int _value = n4 + 1;
                    BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    BlockState _bs2 = world.getBlockState(_pos);
                    Property property4 = _bs2.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property4 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property4).getPossibleValues().contains(_value)) {
                        world.setBlock(_pos, (BlockState)_bs2.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                    }
                } else {
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), Blocks.AIR.defaultBlockState(), 3);
                }
                if (world instanceof Level) {
                    _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.generic.eat")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                    } else {
                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.generic.eat")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                    }
                }
                if (entity instanceof Player) {
                    Player player = (Player)entity;
                    player.getFoodData().eat(6, 0.6f);
                }
                if (blockstate.getBlock() == BlocksPart3.DURIAN_PIZZA.get()) {
                    FruitEffectUsingProcedure.execute(world, entity, new ItemStack((ItemLike)ItemsFood.DURIAN_PIZZA_SLICE.get()));
                } else if (blockstate.getBlock() == BlocksPart3.HAWAIIAN_PIZZA.get()) {
                    FruitEffectUsingProcedure.execute(world, entity, new ItemStack((ItemLike)ItemsFood.HAWAIIAN_PIZZA_SLICE.get()));
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }
}

