package com.besson.manors_bounty.block;

import com.besson.manors_bounty.init.ManorsBountyModItems;
import com.besson.manors_bounty.procedures.DownBlockPlaceCheckProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.ItemsFood;

public class ColorfulFruitParfaitBlockBlock
extends Block
implements SimpleWaterloggedBlock {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public ColorfulFruitParfaitBlockBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.GLASS).strength(0.1f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
        this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)FACING, Direction.NORTH)).setValue((Property)WATERLOGGED, Boolean.valueOf(false)));
    }

    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return state.getFluidState().isEmpty();
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return switch ((Direction)state.getValue((Property)FACING)) {
            default -> Shapes.or((VoxelShape)ColorfulFruitParfaitBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)1.0, (double)10.5), (VoxelShape[])new VoxelShape[]{ColorfulFruitParfaitBlockBlock.box((double)4.9, (double)4.95, (double)4.9, (double)11.1, (double)13.65, (double)11.1), ColorfulFruitParfaitBlockBlock.box((double)6.5, (double)2.999, (double)6.5, (double)9.5, (double)4.999, (double)9.5), ColorfulFruitParfaitBlockBlock.box((double)4.0, (double)14.0, (double)4.0, (double)12.0, (double)18.0, (double)12.0)});
            case NORTH -> Shapes.or((VoxelShape)ColorfulFruitParfaitBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)1.0, (double)10.5), (VoxelShape[])new VoxelShape[]{ColorfulFruitParfaitBlockBlock.box((double)4.9, (double)4.95, (double)4.9, (double)11.1, (double)13.65, (double)11.1), ColorfulFruitParfaitBlockBlock.box((double)6.5, (double)2.999, (double)6.5, (double)9.5, (double)4.999, (double)9.5), ColorfulFruitParfaitBlockBlock.box((double)4.0, (double)14.0, (double)4.0, (double)12.0, (double)18.0, (double)12.0)});
            case EAST -> Shapes.or((VoxelShape)ColorfulFruitParfaitBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)1.0, (double)10.5), (VoxelShape[])new VoxelShape[]{ColorfulFruitParfaitBlockBlock.box((double)4.9, (double)4.95, (double)4.9, (double)11.1, (double)13.65, (double)11.1), ColorfulFruitParfaitBlockBlock.box((double)6.5, (double)2.999, (double)6.5, (double)9.5, (double)4.999, (double)9.5), ColorfulFruitParfaitBlockBlock.box((double)4.0, (double)14.0, (double)4.0, (double)12.0, (double)18.0, (double)12.0)});
            case WEST -> Shapes.or((VoxelShape)ColorfulFruitParfaitBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)1.0, (double)10.5), (VoxelShape[])new VoxelShape[]{ColorfulFruitParfaitBlockBlock.box((double)4.9, (double)4.95, (double)4.9, (double)11.1, (double)13.65, (double)11.1), ColorfulFruitParfaitBlockBlock.box((double)6.5, (double)2.999, (double)6.5, (double)9.5, (double)4.999, (double)9.5), ColorfulFruitParfaitBlockBlock.box((double)4.0, (double)14.0, (double)4.0, (double)12.0, (double)18.0, (double)12.0)});
        };
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(new Property[]{FACING, WATERLOGGED});
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        boolean flag = context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER;
        return (BlockState)((BlockState)super.getStateForPlacement(context).setValue((Property)FACING, context.getHorizontalDirection().getOpposite())).setValue((Property)WATERLOGGED, Boolean.valueOf(flag));
    }

    public BlockState rotate(BlockState state, Rotation rot) {
        return (BlockState)state.setValue((Property)FACING, rot.rotate((Direction)state.getValue((Property)FACING)));
    }

    public BlockState mirror(BlockState state, Mirror mirrorIn) {
        return state.rotate(mirrorIn.getRotation((Direction)state.getValue((Property)FACING)));
    }

    public boolean canSurvive(BlockState blockstate, LevelReader worldIn, BlockPos pos) {
        if (worldIn instanceof LevelAccessor) {
            LevelAccessor world = (LevelAccessor)worldIn;
            int x = pos.getX();
            int y = pos.getY();
            int z = pos.getZ();
            return DownBlockPlaceCheckProcedure.execute(world, x, y, z);
        }
        return super.canSurvive(blockstate, worldIn, pos);
    }

    public FluidState getFluidState(BlockState state) {
        return (Boolean)state.getValue((Property)WATERLOGGED) != false ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor world, BlockPos currentPos, BlockPos facingPos) {
        if (((Boolean)state.getValue((Property)WATERLOGGED)).booleanValue()) {
            world.scheduleTick(currentPos, (Fluid)Fluids.WATER, Fluids.WATER.getTickDelay((LevelReader)world));
        }
        return !state.canSurvive((LevelReader)world, currentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, facing, facingState, world, currentPos, facingPos);
    }

    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter world, BlockPos pos, Player player) {
        return new ItemStack((ItemLike)ItemsFood.COLORFUL_FRUIT_PARFAIT.get());
    }
}

