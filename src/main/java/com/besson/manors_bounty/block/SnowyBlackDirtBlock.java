package com.besson.manors_bounty.block;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.common.util.ForgeSoundType;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.BlocksPart1;

public class SnowyBlackDirtBlock
extends Block {
    public SnowyBlackDirtBlock() {
        super(BlockBehaviour.Properties.of().sound((SoundType)new ForgeSoundType(1.0f, 1.0f, () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.break")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.step")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.place")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.hit")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.fall")))).strength(1.6f, 0.6f).randomTicks().ignitedByLava());
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 15;
    }

    public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (!world.isAreaLoaded(pos, 1)) {
            return;
        }
        BlockState above = world.getBlockState(pos.above());
        if (above.getLightBlock((BlockGetter)world, pos.above()) > 2) {
            world.setBlock(pos, ((Block)BlocksPart1.BLACK_DIRT.get()).defaultBlockState(), 3);
        }
    }

    public BlockState getToolModifiedState(BlockState state, UseOnContext context, ToolAction action, boolean simulate) {
        if (ToolActions.HOE_TILL == action && context.getItemInHand().canPerformAction(action)) {
            return ((Block)BlocksPart1.RICH_BLACK_DIRT_FARMLAND.get()).defaultBlockState();
        }
        return super.getToolModifiedState(state, context, action, simulate);
    }
}

