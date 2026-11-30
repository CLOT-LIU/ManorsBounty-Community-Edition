package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class VineStakeUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        int n;
        Property _value4;
        int n2;
        Property _value22;
        IntegerProperty _integerProp;
        Property property;
        BlockState _bs;
        int n3;
        Property _getip7;
        block34: {
            block33: {
                int n4;
                int n5;
                int n6;
                if (world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock() != ManorsBountyModBlocks.VINE_STAKE.get()) break block33;
                Property property2 = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                if (property2 instanceof IntegerProperty) {
                    IntegerProperty _getip3 = (IntegerProperty)property2;
                    n6 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue((Property)_getip3);
                } else {
                    n6 = -1;
                }
                if (n6 == 2) break block34;
                property2 = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                if (property2 instanceof IntegerProperty) {
                    IntegerProperty _getip5 = (IntegerProperty)property2;
                    n5 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue((Property)_getip5);
                } else {
                    n5 = -1;
                }
                if (n5 == 4) break block34;
                property2 = world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                if (property2 instanceof IntegerProperty) {
                    _getip7 = (IntegerProperty)property2;
                    n4 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).getValue(_getip7);
                } else {
                    n4 = -1;
                }
                if (n4 == 6) break block34;
            }
            if (!world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("minecraft:dirt")))) {
                IntegerProperty _integerProp2;
                int _value3 = 0;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs2 = world.getBlockState(_pos);
                Property property3 = _bs2.getBlock().getStateDefinition().getProperty("blockstate");
                if (property3 instanceof IntegerProperty && (_integerProp2 = (IntegerProperty)property3).getPossibleValues().contains(_value3)) {
                    world.setBlock(_pos, (BlockState)_bs2.setValue((Property)_integerProp2, Integer.valueOf(_value3)), 3);
                }
                _value3 = 0;
                _pos = BlockPos.containing((double)x, (double)y, (double)z);
                _bs2 = world.getBlockState(_pos);
                property3 = _bs2.getBlock().getStateDefinition().getProperty("age");
                if (property3 instanceof IntegerProperty && (_integerProp2 = (IntegerProperty)property3).getPossibleValues().contains(_value3)) {
                    world.setBlock(_pos, (BlockState)_bs2.setValue((Property)_integerProp2, Integer.valueOf(_value3)), 3);
                }
            }
        }
        if ((_getip7 = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
            IntegerProperty _getip13 = (IntegerProperty)_getip7;
            n3 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip13);
        } else {
            n3 = -1;
        }
        if ((n3 == 0 || world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() != ManorsBountyModBlocks.VINE_STAKE.get()) && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() != ManorsBountyModBlocks.VINE_ARBOR.get()) {
            int n7;
            _getip7 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
            if (_getip7 instanceof IntegerProperty) {
                IntegerProperty _getip19 = (IntegerProperty)_getip7;
                n7 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip19);
            } else {
                n7 = -1;
            }
            if (n7 == 2) {
                int _value22b = 1;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                _bs = world.getBlockState(_pos);
                property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value22b)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value22b)), 3);
                }
            }
        }
        if ((_value22 = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
            IntegerProperty _getip22 = (IntegerProperty)_value22;
            n2 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip22);
        } else {
            n2 = -1;
        }
        if ((n2 == 0 || world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() != ManorsBountyModBlocks.VINE_STAKE.get()) && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() != ManorsBountyModBlocks.VINE_ARBOR.get()) {
            int n8;
            _value22 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
            if (_value22 instanceof IntegerProperty) {
                IntegerProperty _getip28 = (IntegerProperty)_value22;
                n8 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip28);
            } else {
                n8 = -1;
            }
            if (n8 == 4) {
                int _value4b = 3;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                _bs = world.getBlockState(_pos);
                property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value4b)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value4b)), 3);
                }
            }
        }
        if ((_value4 = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate")) instanceof IntegerProperty) {
            IntegerProperty _getip31 = (IntegerProperty)_value4;
            n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip31);
        } else {
            n = -1;
        }
        if ((n == 0 || world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() != ManorsBountyModBlocks.VINE_STAKE.get()) && world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() != ManorsBountyModBlocks.VINE_ARBOR.get()) {
            int n9;
            _value4 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
            if (_value4 instanceof IntegerProperty) {
                IntegerProperty _getip37 = (IntegerProperty)_value4;
                n9 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip37);
            } else {
                n9 = -1;
            }
            if (n9 == 6) {
                int _value5 = 5;
                BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                _bs = world.getBlockState(_pos);
                property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value5)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value5)), 3);
                }
            }
        }
    }
}

