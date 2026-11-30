package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class BananaFrondBlockRandomTickProcedure {
    /*
     * Enabled aggressive block sorting
     */
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        int n;
        IntegerProperty _integerProp;
        int n2;
        int n3;
        int n4;
        int n5;
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock() != ManorsBountyModBlocks.BANANA_TREE_STALK.get()) return;
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)z)).getBlock() != ManorsBountyModBlocks.BANANA_TREE_STALK.get()) return;
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 3.0), (double)z)).getBlock() != ManorsBountyModBlocks.BANANA_TREE_STALK.get()) return;
        Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip7 = (IntegerProperty)property;
            n5 = (Integer)blockstate.getValue((Property)_getip7);
        } else {
            n5 = -1;
        }
        if (n5 == 0) {
            IntegerProperty _integerProp2;
            if (!(Math.random() < ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).fruit_tree_blossom)) return;
            if (!world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)(z + 1.0))).canBeReplaced()) return;
            int _value = 1;
            BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
            BlockState _bs = world.getBlockState(_pos);
            Property property2 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
            if (property2 instanceof IntegerProperty && (_integerProp2 = (IntegerProperty)property2).getPossibleValues().contains(_value)) {
                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp2, Integer.valueOf(_value)), 3);
            }
            world.setBlock(BlockPos.containing((double)x, (double)(y - 2.0), (double)(z + 1.0)), ((Block)ManorsBountyModBlocks.BANANA_TREE_FLOWER.get()).defaultBlockState(), 3);
            return;
        }
        Property _value = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
        if (_value instanceof IntegerProperty) {
            IntegerProperty _getip13 = (IntegerProperty)_value;
            n4 = (Integer)blockstate.getValue((Property)_getip13);
        } else {
            n4 = -1;
        }
        if (n4 <= 0) return;
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).canBeReplaced() && world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)(z + 1.0))).getBlock() == ManorsBountyModBlocks.BANANA_TREE_FLOWER.get()) {
            int n6;
            Property _pos = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
            if (_pos instanceof IntegerProperty) {
                IntegerProperty _getip19 = (IntegerProperty)_pos;
                n6 = (Integer)blockstate.getValue((Property)_getip19);
            } else {
                n6 = -1;
            }
            if (n6 == 1) {
                if (!(Math.random() < ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).fruit_tree_fruit * 20.0)) return;
                world.setBlock(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0)), ((Block)ManorsBountyModBlocks.BANANA_TREE_BUNCH.get()).defaultBlockState(), 3);
                int _value2 = 2;
                BlockPos _pos2 = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = world.getBlockState(_pos2);
                Property property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (!(property3 instanceof IntegerProperty)) return;
                IntegerProperty _integerProp3 = (IntegerProperty)property3;
                if (!_integerProp3.getPossibleValues().contains(_value2)) return;
                world.setBlock(_pos2, (BlockState)_bs.setValue((Property)_integerProp3, Integer.valueOf(_value2)), 3);
                return;
            }
        }
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).getBlock() != ManorsBountyModBlocks.BANANA_TREE_BUNCH.get()) return;
        if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)(z + 1.0))).getBlock() != ManorsBountyModBlocks.BANANA_TREE_FLOWER.get()) return;
        if (!(Math.random() < ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).fruit_tree_fruit * 20.0)) return;
        Property _pos2 = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("blockstate");
        if (_pos2 instanceof IntegerProperty) {
            IntegerProperty _getip27 = (IntegerProperty)_pos2;
            n3 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).getValue((Property)_getip27);
        } else {
            n3 = -1;
        }
        if (n3 >= 2) return;
        Property _integerProp3 = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("blockstate");
        if (_integerProp3 instanceof IntegerProperty) {
            IntegerProperty _getip29 = (IntegerProperty)_integerProp3;
            n2 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).getValue((Property)_getip29);
        } else {
            n2 = -1;
        }
        int _value3 = n2 + 1;
        BlockPos _pos = BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0));
        BlockState _bs = world.getBlockState(_pos);
        Property property4 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
        if (property4 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property4).getPossibleValues().contains(_value3)) {
            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value3)), 3);
        }
        Property<?> _propAge = world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)(z + 1.0))).getBlock().getStateDefinition().getProperty("age");
        if (_propAge instanceof IntegerProperty) {
            IntegerProperty _getip32 = (IntegerProperty)_propAge;
            n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)(z + 1.0))).getValue((Property)_getip32);
        } else {
            n = -1;
        }
        _value3 = n + 1;
        _pos = BlockPos.containing((double)x, (double)(y - 2.0), (double)(z + 1.0));
        _bs = world.getBlockState(_pos);
        property4 = _bs.getBlock().getStateDefinition().getProperty("age");
        if (!(property4 instanceof IntegerProperty)) return;
        _integerProp = (IntegerProperty)property4;
        if (!_integerProp.getPossibleValues().contains(_value3)) return;
        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value3)), 3);
    }
}

