package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.entity.MallardDuckEntity;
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

public class MallardDuckTickProcedure {
    private static final int MAX_EGG_LAY_TIME = 9000;

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        boolean placed;
        BlockEntity be;
        if (entity == null || !(entity instanceof MallardDuckEntity)) {
            return;
        }
        MallardDuckEntity duck = (MallardDuckEntity)entity;
        if (duck.isBaby()) {
            return;
        }
        int eggTime = (Integer)duck.getEntityData().get(MallardDuckEntity.DATA_EggLayTime);
        if (eggTime > 0) {
            duck.getEntityData().set(MallardDuckEntity.DATA_EggLayTime, (eggTime - 1));
            return;
        }
        ItemStack eggStack = new ItemStack((ItemLike)ItemsPlain.MALLARD_DUCK_EGG.get());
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
                MallardDuckTickProcedure.playLaySound(world, belowPos);
                be.setChanged();
                return true;
            }
            return false;
        }).orElse(false).booleanValue())) {
            duck.getEntityData().set(MallardDuckEntity.DATA_EggLayTime, 9000);
            return;
        }
        if (!world.isClientSide() && world instanceof Level) {
            Level level = (Level)world;
            ItemEntity itemEntity = new ItemEntity(level, x, y, z, eggStack.copy());
            itemEntity.setPickUpDelay(10);
            level.addFreshEntity((Entity)itemEntity);
            level.playSound(null, duck.blockPosition(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.chicken.egg")), SoundSource.NEUTRAL, 0.5f, 0.8f + level.random.nextFloat() * 0.4f);
        }
        duck.getEntityData().set(MallardDuckEntity.DATA_EggLayTime, 9000);
    }

    private static void playLaySound(LevelAccessor world, BlockPos pos) {
        if (!world.isClientSide() && world instanceof Level) {
            Level level = (Level)world;
            level.playSound(null, pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.chicken.egg")), SoundSource.NEUTRAL, 0.5f, 0.8f + level.getRandom().nextFloat() * 0.4f);
        }
    }
}

