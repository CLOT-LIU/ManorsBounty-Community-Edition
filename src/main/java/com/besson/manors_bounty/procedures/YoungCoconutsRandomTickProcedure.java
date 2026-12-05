package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.BlocksPart4;

public class YoungCoconutsRandomTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() == BlocksPart4.COCONUT_TREE_LEAVES.get()) {
            int n;
            Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
            if (property instanceof IntegerProperty) {
                IntegerProperty _getip3 = (IntegerProperty)property;
                n = (Integer)blockstate.getValue((Property)_getip3);
            } else {
                n = -1;
            }
            if (n < 3) {
                if (Math.random() < 0.3) {
                    IntegerProperty _integerProp;
                    int n2;
                    Property property2 = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property2 instanceof IntegerProperty) {
                        IntegerProperty _getip5 = (IntegerProperty)property2;
                        n2 = (Integer)blockstate.getValue((Property)_getip5);
                    } else {
                        n2 = -1;
                    }
                    int _value = n2 + 1;
                    BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    BlockState _bs = world.getBlockState(_pos);
                    Property property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                    }
                }
            } else if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).canBeReplaced() || world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)z)).canBeReplaced()) {
                IntegerProperty _integerProp;
                int _value = 0;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos);
                Property property4 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (property4 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property4).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
                if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).canBeReplaced() && world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    FallingBlockEntity.fall((Level)_level, (BlockPos)BlockPos.containing((double)x, (double)(y - 1.0), (double)z), (BlockState)((Block)BlocksPart4.YOUNG_COCONUT.get()).defaultBlockState());
                }
                if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)z)).canBeReplaced() && world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    FallingBlockEntity.fall((Level)_level, (BlockPos)BlockPos.containing((double)x, (double)(y - 2.0), (double)z), (BlockState)((Block)BlocksPart4.YOUNG_COCONUT.get()).defaultBlockState());
                }
                if (world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.wood.break")), SoundSource.BLOCKS, 1.0f, 1.0f);
                    } else {
                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.wood.break")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                    }
                }
            }
        } else {
            BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
            Block.dropResources((BlockState)world.getBlockState(_pos), (LevelAccessor)world, (BlockPos)BlockPos.containing((double)(x + 0.5), (double)y, (double)(z + 0.5)), null);
            world.destroyBlock(_pos, false);
        }
    }
}

