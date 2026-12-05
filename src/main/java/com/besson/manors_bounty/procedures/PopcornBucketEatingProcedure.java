package com.besson.manors_bounty.procedures;

import java.util.Map;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.ItemsPlain;

public class PopcornBucketEatingProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
        ItemStack _ist;
        Player _player;
        if (entity == null) {
            return;
        }
        if (entity instanceof Player) {
            Player player = (Player)entity;
            player.getFoodData().eat(1, 0.6f);
        }
        if ((itemstack.getDamageValue() == 5 || itemstack.getDamageValue() == 11 || itemstack.getDamageValue() == 17) && world instanceof Level) {
            Level _level = (Level)world;
            if (!_level.isClientSide()) {
                _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.burp")), SoundSource.PLAYERS, 0.5f, 1.0f);
            } else {
                _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.burp")), SoundSource.PLAYERS, 0.5f, 1.0f, false);
            }
        }
        if (itemstack.isEnchanted()) {
            Map _enchantments;
            if (EnchantmentHelper.getItemEnchantmentLevel((Enchantment)Enchantments.UNBREAKING, (ItemStack)itemstack) != 0 && (_enchantments = EnchantmentHelper.getEnchantments((ItemStack)itemstack)).containsKey(Enchantments.UNBREAKING)) {
                _enchantments.remove(Enchantments.UNBREAKING);
                EnchantmentHelper.setEnchantments((Map)_enchantments, (ItemStack)itemstack);
            }
            if (EnchantmentHelper.getItemEnchantmentLevel((Enchantment)Enchantments.MENDING, (ItemStack)itemstack) != 0 && (_enchantments = EnchantmentHelper.getEnchantments((ItemStack)itemstack)).containsKey(Enchantments.MENDING)) {
                _enchantments.remove(Enchantments.MENDING);
                EnchantmentHelper.setEnchantments((Map)_enchantments, (ItemStack)itemstack);
            }
        }
        if (itemstack.getItem() == ItemsPlain.POPCORN_BUCKET.get()) {
            if (itemstack.getDamageValue() == 17) {
                _ist = itemstack;
                if (_ist.hurt(1, RandomSource.create(), null)) {
                    _ist.shrink(1);
                    _ist.setDamageValue(0);
                }
                if (entity instanceof Player) {
                    _player = (Player)entity;
                    ItemStack _setstack = new ItemStack((ItemLike)ItemsPlain.EMPTY_POPCORN_BUCKET.get()).copy();
                    _setstack.setCount(1);
                    ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
                }
            } else {
                _ist = itemstack;
                if (_ist.hurt(1, RandomSource.create(), null)) {
                    _ist.shrink(1);
                    _ist.setDamageValue(0);
                }
            }
        } else if (itemstack.getItem() == ItemsPlain.SALTED_POPCORN_BUCKET.get()) {
            if (itemstack.getDamageValue() == 17) {
                _ist = itemstack;
                if (_ist.hurt(1, RandomSource.create(), null)) {
                    _ist.shrink(1);
                    _ist.setDamageValue(0);
                }
                if (entity instanceof Player) {
                    _player = (Player)entity;
                    ItemStack _setstack = new ItemStack((ItemLike)ItemsPlain.EMPTY_SALTED_POPCORN_BUCKET.get()).copy();
                    _setstack.setCount(1);
                    ItemHandlerHelper.giveItemToPlayer((Player)_player, (ItemStack)_setstack);
                }
            } else {
                _ist = itemstack;
                if (_ist.hurt(1, RandomSource.create(), null)) {
                    _ist.shrink(1);
                    _ist.setDamageValue(0);
                }
            }
        }
    }
}

