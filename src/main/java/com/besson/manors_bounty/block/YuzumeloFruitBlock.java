package com.besson.manors_bounty.block;

import com.besson.manors_bounty.HangingFruitBlock;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.BlocksPart3;

public class YuzumeloFruitBlock
extends HangingFruitBlock {
    public YuzumeloFruitBlock() {
        super(MapColor.PLANT, SoundType.BAMBOO, 0.6f);
    }

    @Override
    protected Block getParentLeavesBlock() {
        return (Block)BlocksPart3.YUZUMELO_LEAVES.get();
    }

    @Override
    protected VoxelShape getShapeForAge(int age) {
        return switch (age) {
            case 1 -> Shapes.or((VoxelShape)YuzumeloFruitBlock.box((double)4.0, (double)2.0, (double)4.0, (double)12.0, (double)12.0, (double)12.0), (VoxelShape)YuzumeloFruitBlock.box((double)5.5, (double)12.0, (double)5.5, (double)10.5, (double)14.0, (double)10.5));
            case 2 -> Shapes.or((VoxelShape)YuzumeloFruitBlock.box((double)3.0, (double)0.0, (double)3.0, (double)13.0, (double)12.0, (double)13.0), (VoxelShape)YuzumeloFruitBlock.box((double)5.0, (double)12.0, (double)5.0, (double)11.0, (double)14.0, (double)11.0));
            default -> Shapes.or((VoxelShape)YuzumeloFruitBlock.box((double)5.0, (double)6.0, (double)5.0, (double)11.0, (double)13.0, (double)11.0), (VoxelShape)YuzumeloFruitBlock.box((double)6.0, (double)13.0, (double)6.0, (double)10.0, (double)14.0, (double)10.0));
        };
    }
}

