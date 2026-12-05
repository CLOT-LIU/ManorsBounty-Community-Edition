package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.ItemsPlain;

public class GrapeTwinPaleteriaBreakProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
        ItemStack itemStack;
        ItemStack _setstack;
        Player _player;
        block19: {
            block18: {
                if (entity == null) {
                    return;
                }
                if (!(entity instanceof Player)) break block18;
                Player _plr = (Player)entity;
                if (_plr.getAbilities().instabuild) break block19;
            }
            itemstack.shrink(1);
        }
        if (entity instanceof Player) {
            _player = (Player)entity;
            _setstack = new ItemStack((ItemLike)ItemsPlain.GRAPE_PALETERIA.get()).copy();
            _setstack.setCount(1);
            ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
        }
        if (entity instanceof Player) {
            _player = (Player)entity;
            _setstack = new ItemStack((ItemLike)ItemsPlain.MUSCAT_GRAPE_PALETERIA.get()).copy();
            _setstack.setCount(1);
            ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
        }
        if (world instanceof Level) {
            Level _level = (Level)world;
            if (!_level.isClientSide()) {
                _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.glass.place")), SoundSource.PLAYERS, 1.0f, 1.0f);
            } else {
                _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.glass.place")), SoundSource.PLAYERS, 1.0f, 1.0f, false);
            }
        }
        if (entity instanceof LivingEntity) {
            LivingEntity _livEnt = (LivingEntity)entity;
            itemStack = _livEnt.getMainHandItem();
        } else {
            itemStack = ItemStack.EMPTY;
        }
        if (itemStack.getItem() == itemstack.getItem()) {
            if (entity instanceof LivingEntity) {
                LivingEntity _entity = (LivingEntity)entity;
                _entity.swing(InteractionHand.MAIN_HAND, true);
            }
        } else {
            ItemStack itemStack2;
            if (entity instanceof LivingEntity) {
                LivingEntity _livEnt = (LivingEntity)entity;
                itemStack2 = _livEnt.getOffhandItem();
            } else {
                itemStack2 = ItemStack.EMPTY;
            }
            if (itemStack2.getItem() == itemstack.getItem() && entity instanceof LivingEntity) {
                LivingEntity _entity = (LivingEntity)entity;
                _entity.swing(InteractionHand.OFF_HAND, true);
            }
        }
    }
}

