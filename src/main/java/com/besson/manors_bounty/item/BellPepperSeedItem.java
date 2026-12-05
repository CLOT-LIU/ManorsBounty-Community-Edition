package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import com.besson.manors_bounty.init.BlocksPart5;

public class BellPepperSeedItem
extends Item {
    public BellPepperSeedItem() {
        super(new Item.Properties());
    }

    public InteractionResult useOn(UseOnContext context) {
        Level world = context.getLevel();
        BlockPos placePos = context.getClickedPos().relative(context.getClickedFace());
        Block bush = world.dimension() == Level.END ? (Block)BlocksPart5.END_PEPPER_BUSH.get() : (world.dimension() == Level.NETHER ? (Block)BlocksPart5.PIMENTO_BUSH.get() : (Block)BlocksPart5.GREEN_BELL_PEPPER_BUSH.get());
        BlockState placeState = bush.defaultBlockState();
        if (world.getBlockState(placePos).canBeReplaced() && placeState.canSurvive((LevelReader)world, placePos)) {
            if (!world.isClientSide) {
                world.setBlock(placePos, placeState, 3);
                SoundType sound = placeState.getSoundType();
                world.playSound(null, placePos, sound.getPlaceSound(), SoundSource.BLOCKS, (sound.getVolume() + 1.0f) / 2.0f, sound.getPitch() * 0.8f);
                ItemStack stack = context.getItemInHand();
                if (context.getPlayer() != null && !context.getPlayer().getAbilities().instabuild) {
                    stack.shrink(1);
                }
            }
            return InteractionResult.sidedSuccess((boolean)world.isClientSide);
        }
        return InteractionResult.PASS;
    }
}

