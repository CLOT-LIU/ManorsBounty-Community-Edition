package com.besson.manors_bounty.block;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.common.util.ForgeSoundType;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart1;

public class BlackDirtTruffleBlock
extends Block {
    public BlackDirtTruffleBlock() {
        super(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_GRAY).sound((SoundType)new ForgeSoundType(1.0f, 1.0f, () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.break")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.step")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.place")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.hit")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.fall")))).strength(1.6f, 0.6f).ignitedByLava());
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 15;
    }

    public BlockState getToolModifiedState(BlockState state, UseOnContext context, ToolAction action, boolean simulate) {
        if (ToolActions.HOE_TILL == action && context.getItemInHand().canPerformAction(action)) {
            Level level;
            if (!simulate && (level = context.getLevel()) instanceof ServerLevel) {
                ServerLevel serverLevel = (ServerLevel)level;
                BlockPos pos = context.getClickedPos();
                int count = Mth.nextInt((RandomSource)serverLevel.random, (int)1, (int)3);
                ItemEntity drop = new ItemEntity((Level)serverLevel, (double)pos.getX() + 0.5, (double)pos.getY() + 1.0, (double)pos.getZ() + 0.5, new ItemStack((ItemLike)ItemsPlain.TRUFFLE.get(), count));
                drop.setPickUpDelay(10);
                serverLevel.addFreshEntity((Entity)drop);
            }
            return ((Block)BlocksPart1.BLACK_DIRT.get()).defaultBlockState();
        }
        return super.getToolModifiedState(state, context, action, simulate);
    }
}

