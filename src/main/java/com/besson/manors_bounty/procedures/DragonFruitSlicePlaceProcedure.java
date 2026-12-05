package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.procedures.ShiftDownVariableBlockPlaceProcedure;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import com.besson.manors_bounty.init.BlocksPart2;

public class DragonFruitSlicePlaceProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Direction direction, Entity entity, ItemStack itemstack) {
        if (direction == null || entity == null) {
            return InteractionResult.PASS;
        }
        double type = 0.0;
        return ShiftDownVariableBlockPlaceProcedure.execute(world, x, y, z, new Object(){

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
        }.with(((Block)BlocksPart2.DRAGON_FRUIT_SLICE_BLOCK.get()).defaultBlockState(), "blockstate", Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)5)), direction, entity, itemstack);
    }
}

