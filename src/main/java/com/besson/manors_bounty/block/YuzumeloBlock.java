package com.besson.manors_bounty.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class YuzumeloBlock
extends FallingBlock {
    public YuzumeloBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.BAMBOO).strength(0.6f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
    }

    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.or((VoxelShape)YuzumeloBlock.box((double)3.0, (double)0.0, (double)3.0, (double)13.0, (double)12.0, (double)13.0), (VoxelShape)YuzumeloBlock.box((double)5.0, (double)12.0, (double)5.0, (double)11.0, (double)14.0, (double)11.0));
    }
}

