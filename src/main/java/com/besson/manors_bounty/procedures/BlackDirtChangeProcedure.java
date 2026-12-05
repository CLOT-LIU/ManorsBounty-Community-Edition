package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.BlocksPart1;

public class BlackDirtChangeProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        block15: {
            block17: {
                ItemStack _ist;
                block16: {
                    block14: {
                        ItemStack itemStack;
                        ItemStack itemStack2;
                        if (entity == null) {
                            return InteractionResult.PASS;
                        }
                        if (entity instanceof LivingEntity) {
                            LivingEntity _livEnt = (LivingEntity)entity;
                            itemStack2 = _livEnt.getMainHandItem();
                        } else {
                            itemStack2 = ItemStack.EMPTY;
                        }
                        if (itemStack2.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("minecraft:hoes")))) break block14;
                        if (entity instanceof LivingEntity) {
                            LivingEntity _livEnt = (LivingEntity)entity;
                            itemStack = _livEnt.getMainHandItem();
                        } else {
                            itemStack = ItemStack.EMPTY;
                        }
                        if (!itemStack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("forge:tools/hoes")))) break block15;
                    }
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), ((Block)BlocksPart1.RICH_BLACK_DIRT_FARMLAND.get()).defaultBlockState(), 3);
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.hoe.till")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.hoe.till")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    if (!(entity instanceof Player)) break block16;
                    Player _plr = (Player)entity;
                    if (_plr.getAbilities().instabuild) break block17;
                }
                if (entity instanceof LivingEntity) {
                    LivingEntity _livEnt = (LivingEntity)entity;
                    _ist = _livEnt.getMainHandItem();
                } else {
                    _ist = ItemStack.EMPTY;
                }
                if (_ist.hurt(1, RandomSource.create(), null)) {
                    _ist.shrink(1);
                    _ist.setDamageValue(0);
                }
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}

