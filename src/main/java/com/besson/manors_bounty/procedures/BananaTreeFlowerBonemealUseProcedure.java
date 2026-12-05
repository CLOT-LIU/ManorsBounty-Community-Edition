package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import com.besson.manors_bounty.init.BlocksPart3;

public class BananaTreeFlowerBonemealUseProcedure {
    /*
     * Enabled aggressive block sorting
     */
    public static void execute(LevelAccessor world, double x, double y, double z) {
        int n;
        IntegerProperty _integerProp;
        int n2;
        Property property;
        if (!(Math.random() < 0.33)) return;
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).canBeReplaced()) {
            int n3;
            Property property2 = world.getBlockState(BlockPos.containing((double)x, (double)(y + 2.0), (double)(z - 1.0))).getBlock().getStateDefinition().getProperty("blockstate");
            if (property2 instanceof IntegerProperty) {
                IntegerProperty _getip3 = (IntegerProperty)property2;
                n3 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 2.0), (double)(z - 1.0))).getValue((Property)_getip3);
            } else {
                n3 = -1;
            }
            if (n3 < 2) {
                world.setBlock(BlockPos.containing((double)x, (double)(y + 1.0), (double)z), ((Block)BlocksPart3.BANANA_TREE_BUNCH.get()).defaultBlockState(), 3);
                return;
            }
        }
        if ((property = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
            IntegerProperty _getip6 = (IntegerProperty)property;
            n2 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip6);
        } else {
            n2 = -1;
        }
        int _value = n2 + 1;
        BlockPos _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
        BlockState _bs = world.getBlockState(_pos);
        Property property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
        if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
        }
        Property<?> _propAge = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("age");
        if (_propAge instanceof IntegerProperty) {
            IntegerProperty _getip9 = (IntegerProperty)_propAge;
            n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip9);
        } else {
            n = -1;
        }
        _value = n + 1;
        _pos = BlockPos.containing((double)x, (double)y, (double)z);
        _bs = world.getBlockState(_pos);
        property3 = _bs.getBlock().getStateDefinition().getProperty("age");
        if (!(property3 instanceof IntegerProperty)) return;
        _integerProp = (IntegerProperty)property3;
        if (!_integerProp.getPossibleValues().contains(_value)) return;
        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
    }
}

