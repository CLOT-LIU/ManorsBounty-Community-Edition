package com.besson.manors_bounty.block;

import com.besson.manors_bounty.HangingFruitBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.BlocksPart2;

public class DurianFruitBlock
extends HangingFruitBlock {
    public DurianFruitBlock() {
        super(MapColor.TERRACOTTA_LIGHT_GREEN, SoundType.BAMBOO, 0.6f);
    }

    @Override
    protected Block getParentLeavesBlock() {
        return (Block)BlocksPart2.DURIAN_TREE_LEAVES.get();
    }

    @Override
    protected VoxelShape getShapeForAge(int age) {
        return switch (age) {
            case 1 -> DurianFruitBlock.box((double)3.5, (double)4.0, (double)3.5, (double)12.5, (double)14.0, (double)12.5);
            case 2 -> Shapes.or((VoxelShape)DurianFruitBlock.box((double)2.0, (double)1.0, (double)2.0, (double)14.0, (double)14.0, (double)14.0), (VoxelShape)DurianFruitBlock.box((double)7.0, (double)14.0, (double)7.0, (double)9.0, (double)16.0, (double)9.0));
            default -> DurianFruitBlock.box((double)5.0, (double)7.0, (double)5.0, (double)11.0, (double)14.0, (double)11.0);
        };
    }
}

