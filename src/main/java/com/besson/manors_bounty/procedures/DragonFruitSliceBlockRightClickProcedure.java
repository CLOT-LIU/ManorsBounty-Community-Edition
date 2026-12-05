package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.BlocksPart2;

public class DragonFruitSliceBlockRightClickProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return InteractionResult.PASS;
        }
        double type = 0.0;
        if (!entity.isShiftKeyDown()) {
            type = Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)5);
            world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), new Object(){

                /*
                 * Enabled aggressive block sorting
                 */
                public BlockState with(BlockState _bs, String _property, int _newValue) {
                    BlockState blockState;
                    Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                    if (_prop instanceof IntegerProperty) {
                        IntegerProperty _ip = (IntegerProperty)_prop;
                        if (_prop.getPossibleValues().contains(_newValue)) {
                            blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                            return blockState;
                        }
                    }
                    blockState = _bs;
                    return blockState;
                }
            }.with(((Block)BlocksPart2.DRAGON_FRUIT_SLICE_BLOCK.get()).defaultBlockState(), "blockstate", (int)type), 3);
            if (!world.isClientSide() && world instanceof Level) {
                Level _level = (Level)world;
                if (!_level.isClientSide()) {
                    _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.bamboo_wood.place")), SoundSource.BLOCKS, 1.0f, 1.0f);
                } else {
                    _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.bamboo_wood.place")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                }
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}

