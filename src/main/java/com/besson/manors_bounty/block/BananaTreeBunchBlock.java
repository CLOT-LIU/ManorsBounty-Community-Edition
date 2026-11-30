package com.besson.manors_bounty.block;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BananaTreeBunchBlock
extends BaseEntityBlock
implements EntityBlock {
    public static final IntegerProperty BLOCKSTATE = IntegerProperty.create((String)"blockstate", (int)0, (int)2);
    public static final IntegerProperty ANIMATION = IntegerProperty.create((String)"animation", (int)0, (int)1);

    public BananaTreeBunchBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.WOOL).strength(2.0f).lightLevel(s -> {
                if ((Integer)s.getValue(BLOCKSTATE) == 1) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 2) {
                    return 0;
                }
                return 0;
            }).noOcclusion().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false));
    }

    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return ((BlockEntityType)ManorsBountyModBlockEntities.BANANA_TREE_BUNCH.get()).create(blockPos, blockState);
    }

    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 1) {
            return BananaTreeBunchBlock.box((double)1.5, (double)3.0, (double)5.5, (double)14.5, (double)16.0, (double)14.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 2) {
            return BananaTreeBunchBlock.box((double)0.5, (double)3.0, (double)5.0, (double)15.5, (double)16.0, (double)15.0);
        }
        return BananaTreeBunchBlock.box((double)3.0, (double)3.0, (double)5.5, (double)13.0, (double)16.0, (double)14.0);
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{ANIMATION, BLOCKSTATE});
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState();
    }
}

