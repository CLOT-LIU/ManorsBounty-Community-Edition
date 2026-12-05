package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.entity.BresseChickenEntity;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart5;

public class BresseChickenTickProcedure {
    private static final int MAX_EGG_LAY_TIME = 9000;

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        boolean placed;
        BlockEntity be;
        if (entity == null || !(entity instanceof BresseChickenEntity)) {
            return;
        }
        BresseChickenEntity chicken = (BresseChickenEntity)entity;
        if (!chicken.isBaby()) {
            if (entity.getDisplayName().getString().toUpperCase().equals("CHARLIE")) {
                chicken.getEntityData().set(BresseChickenEntity.DATA_new_texture, "bresse_chicken_blue");
                chicken.setTexture((String)chicken.getEntityData().get(BresseChickenEntity.DATA_new_texture));
            } else {
                chicken.setTexture((String)chicken.getEntityData().get(BresseChickenEntity.DATA_origin_texture));
            }
        }
        if (chicken.isBaby()) {
            return;
        }
        int eggTime = (Integer)chicken.getEntityData().get(BresseChickenEntity.DATA_EggLayTime);
        String origin = (String)chicken.getEntityData().get(BresseChickenEntity.DATA_origin_texture);
        ItemStack eggStack = "bresse_chicken_pink".equals(origin) ? new ItemStack((ItemLike)ItemsPlain.PINK_BRESSE_CHICKEN_EGG.get()) : new ItemStack((ItemLike)ItemsPlain.BRESSE_CHICKEN_EGG.get());
        if (eggTime > 0) {
            chicken.getEntityData().set(BresseChickenEntity.DATA_EggLayTime, (eggTime - 1));
            return;
        }
        BlockPos belowPos = BlockPos.containing((double)x, (double)(y - 0.1), (double)z);
        boolean onNest = world.getBlockState(belowPos).is((Block)BlocksPart5.HAY_NEST.get());
        if (onNest && (be = world.getBlockEntity(belowPos)) != null && (placed = be.getCapability(ForgeCapabilities.ITEM_HANDLER, null).map(cap -> {
            if (!(cap instanceof IItemHandlerModifiable)) {
                return false;
            }
            IItemHandlerModifiable handler = (IItemHandlerModifiable)cap;
            for (int i = 0; i < 3; ++i) {
                if (!handler.getStackInSlot(i).isEmpty()) continue;
                handler.setStackInSlot(i, eggStack.copy());
                BresseChickenTickProcedure.playLaySound(world, belowPos);
                be.setChanged();
                return true;
            }
            return false;
        }).orElse(false).booleanValue())) {
            chicken.getEntityData().set(BresseChickenEntity.DATA_EggLayTime, 9000);
            return;
        }
        if (!world.isClientSide() && world instanceof Level) {
            Level level = (Level)world;
            ItemEntity itemEntity = new ItemEntity(level, x, y, z, eggStack.copy());
            itemEntity.setPickUpDelay(10);
            level.addFreshEntity((Entity)itemEntity);
            level.playSound(null, chicken.blockPosition(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.chicken.egg")), SoundSource.NEUTRAL, 0.5f, 0.8f + level.random.nextFloat() * 0.4f);
        }
        chicken.getEntityData().set(BresseChickenEntity.DATA_EggLayTime, 9000);
    }

    private static void playLaySound(LevelAccessor world, BlockPos pos) {
        if (!world.isClientSide() && world instanceof Level) {
            Level level = (Level)world;
            level.playSound(null, pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.chicken.egg")), SoundSource.NEUTRAL, 0.5f, 0.8f + level.getRandom().nextFloat() * 0.4f);
        }
    }
}

