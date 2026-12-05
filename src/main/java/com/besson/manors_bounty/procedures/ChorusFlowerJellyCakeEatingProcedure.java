package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModItems;
import com.besson.manors_bounty.procedures.FruitEffectUsingProcedure;
import com.besson.manors_bounty.procedures.LainCakesEatingProcedure;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import com.besson.manors_bounty.init.ItemsFood;

public class ChorusFlowerJellyCakeEatingProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
        block16: {
            block15: {
                int n;
                block14: {
                    if (entity == null) {
                        return InteractionResult.PASS;
                    }
                    if (!(entity instanceof Player)) break block14;
                    Player _plr = (Player)entity;
                    if (_plr.getAbilities().instabuild) break block15;
                }
                if (entity instanceof Player) {
                    Player _plr = (Player)entity;
                    n = _plr.getFoodData().getFoodLevel();
                } else {
                    n = 0;
                }
                if (n >= 20) break block16;
            }
            if (!entity.isShiftKeyDown()) {
                ItemStack itemStack;
                if (entity instanceof LivingEntity) {
                    LivingEntity _livEnt = (LivingEntity)entity;
                    itemStack = _livEnt.getMainHandItem();
                } else {
                    itemStack = ItemStack.EMPTY;
                }
                if (itemStack.getItem() != ItemsFood.CAKE_TONGS.get()) {
                    ItemStack itemStack2;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        itemStack2 = _livEnt.getOffhandItem();
                    } else {
                        itemStack2 = ItemStack.EMPTY;
                    }
                    if (itemStack2.getItem() != ItemsFood.CAKE_TONGS.get()) {
                        LainCakesEatingProcedure.execute(world, x, y, z, blockstate);
                        FruitEffectUsingProcedure.execute(world, entity, new ItemStack((ItemLike)ItemsFood.CHORUS_FLOWER_JELLY_CAKE_SLICE.get()));
                        if (entity instanceof Player) {
                            Player player = (Player)entity;
                            player.getFoodData().eat(2, 0.2f);
                        }
                        return InteractionResult.SUCCESS;
                    }
                }
            }
        }
        return InteractionResult.PASS;
    }
}

