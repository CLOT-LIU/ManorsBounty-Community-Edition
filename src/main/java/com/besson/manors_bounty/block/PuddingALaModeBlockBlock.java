package com.besson.manors_bounty.block;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModBlockEntities;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.ItemsFood;

public class PuddingALaModeBlockBlock
extends BaseEntityBlock
implements SimpleWaterloggedBlock,
EntityBlock {
    public static final IntegerProperty ANIMATION = IntegerProperty.create((String)"animation", (int)0, (int)1);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public PuddingALaModeBlockBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.GLASS).strength(0.1f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
        this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)FACING, Direction.NORTH)).setValue((Property)WATERLOGGED, Boolean.valueOf(false)));
    }

    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return ((BlockEntityType)ManorsBountyModBlockEntities.PUDDING_A_LA_MODE_BLOCK.get()).create(blockPos, blockState);
    }

    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return state.getFluidState().isEmpty();
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return switch ((Direction)state.getValue((Property)FACING)) {
            default -> Shapes.or((VoxelShape)PuddingALaModeBlockBlock.box((double)0.5, (double)3.0, (double)4.0, (double)15.5, (double)6.5, (double)12.0), (VoxelShape[])new VoxelShape[]{PuddingALaModeBlockBlock.box((double)2.5, (double)6.5, (double)4.75, (double)13.5, (double)8.5, (double)11.25), PuddingALaModeBlockBlock.box((double)1.5, (double)6.5, (double)6.0, (double)14.5, (double)11.25, (double)10.0), PuddingALaModeBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)1.0, (double)10.5)});
            case NORTH -> Shapes.or((VoxelShape)PuddingALaModeBlockBlock.box((double)0.5, (double)3.0, (double)4.0, (double)15.5, (double)6.5, (double)12.0), (VoxelShape[])new VoxelShape[]{PuddingALaModeBlockBlock.box((double)2.5, (double)6.5, (double)4.75, (double)13.5, (double)8.5, (double)11.25), PuddingALaModeBlockBlock.box((double)1.5, (double)6.5, (double)6.0, (double)14.5, (double)11.25, (double)10.0), PuddingALaModeBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)1.0, (double)10.5)});
            case EAST -> Shapes.or((VoxelShape)PuddingALaModeBlockBlock.box((double)4.0, (double)3.0, (double)0.5, (double)12.0, (double)6.5, (double)15.5), (VoxelShape[])new VoxelShape[]{PuddingALaModeBlockBlock.box((double)4.75, (double)6.5, (double)2.5, (double)11.25, (double)8.5, (double)13.5), PuddingALaModeBlockBlock.box((double)6.0, (double)6.5, (double)1.5, (double)10.0, (double)11.25, (double)14.5), PuddingALaModeBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)1.0, (double)10.5)});
            case WEST -> Shapes.or((VoxelShape)PuddingALaModeBlockBlock.box((double)4.0, (double)3.0, (double)0.5, (double)12.0, (double)6.5, (double)15.5), (VoxelShape[])new VoxelShape[]{PuddingALaModeBlockBlock.box((double)4.75, (double)6.5, (double)2.5, (double)11.25, (double)8.5, (double)13.5), PuddingALaModeBlockBlock.box((double)6.0, (double)6.5, (double)1.5, (double)10.0, (double)11.25, (double)14.5), PuddingALaModeBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)1.0, (double)10.5)});
        };
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{ANIMATION, FACING, WATERLOGGED});
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        boolean flag = context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER;
        return (BlockState)((BlockState)this.defaultBlockState().setValue((Property)FACING, context.getHorizontalDirection().getOpposite())).setValue((Property)WATERLOGGED, Boolean.valueOf(flag));
    }

    public BlockState rotate(BlockState state, Rotation rot) {
        return (BlockState)state.setValue((Property)FACING, rot.rotate((Direction)state.getValue((Property)FACING)));
    }

    public BlockState mirror(BlockState state, Mirror mirrorIn) {
        return state.rotate(mirrorIn.getRotation((Direction)state.getValue((Property)FACING)));
    }

    public FluidState getFluidState(BlockState state) {
        return (Boolean)state.getValue((Property)WATERLOGGED) != false ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor world, BlockPos currentPos, BlockPos facingPos) {
        if (((Boolean)state.getValue((Property)WATERLOGGED)).booleanValue()) {
            world.scheduleTick(currentPos, (Fluid)Fluids.WATER, Fluids.WATER.getTickDelay((LevelReader)world));
        }
        return super.updateShape(state, facing, facingState, world, currentPos, facingPos);
    }

    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter world, BlockPos pos, Player player) {
        return new ItemStack((ItemLike)ItemsFood.PUDDING_A_LA_MODE.get());
    }

    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        List dropsOriginal = super.getDrops(state, builder);
        if (!dropsOriginal.isEmpty()) {
            return dropsOriginal;
        }
        return Collections.singletonList(new ItemStack((ItemLike)ItemsFood.PUDDING_A_LA_MODE.get()));
    }
}

