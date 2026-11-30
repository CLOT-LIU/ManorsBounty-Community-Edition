package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.procedures.BananaFrondSaplingRandomTickProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;

public class BananaFrondSaplingBonemealUseProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        block15: {
            ItemStack itemStack;
            block14: {
                block17: {
                    ItemStack itemStack2;
                    block16: {
                        ItemStack itemStack3;
                        if (entity == null) {
                            return InteractionResult.PASS;
                        }
                        if (world.isClientSide()) break block14;
                        if (entity instanceof LivingEntity) {
                            LivingEntity _livEnt = (LivingEntity)entity;
                            itemStack3 = _livEnt.getMainHandItem();
                        } else {
                            itemStack3 = ItemStack.EMPTY;
                        }
                        if (itemStack3.getItem() != Items.BONE_MEAL) break block15;
                        BananaFrondSaplingRandomTickProcedure.execute(world, x, y, z);
                        if (world instanceof Level) {
                            Level _level = (Level)world;
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.bone_meal.use")), SoundSource.BLOCKS, 1.0f, 1.0f);
                            } else {
                                _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.bone_meal.use")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                            }
                        }
                        if (!(entity instanceof Player)) break block16;
                        Player _plr = (Player)entity;
                        if (_plr.getAbilities().instabuild) break block17;
                    }
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        itemStack2 = _livEnt.getMainHandItem();
                    } else {
                        itemStack2 = ItemStack.EMPTY;
                    }
                    itemStack2.shrink(1);
                }
                return InteractionResult.SUCCESS;
            }
            if (entity instanceof LivingEntity) {
                LivingEntity _livEnt = (LivingEntity)entity;
                itemStack = _livEnt.getMainHandItem();
            } else {
                itemStack = ItemStack.EMPTY;
            }
            if (itemStack.getItem() == Items.BONE_MEAL) {
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }
}

