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
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.ItemsPlain;

public class BaguetteBlockBlock
extends Block {
    public static final IntegerProperty BLOCKSTATE = IntegerProperty.create((String)"blockstate", (int)0, (int)2);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public BaguetteBlockBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.WOOL).strength(0.2f).lightLevel(s -> {
                if ((Integer)s.getValue(BLOCKSTATE) == 1) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 2) {
                    return 0;
                }
                return 0;
            }).noOcclusion().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false).dynamicShape());
        this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)FACING, Direction.NORTH));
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
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 1) {
            return switch ((Direction)state.getValue((Property)FACING)) {
                default -> Shapes.or((VoxelShape)BaguetteBlockBlock.box((double)9.2, (double)0.0, (double)0.0, (double)12.8, (double)2.02, (double)16.0), (VoxelShape)BaguetteBlockBlock.box((double)3.2, (double)0.0, (double)0.0, (double)6.8, (double)2.02, (double)16.0));
                case NORTH -> Shapes.or((VoxelShape)BaguetteBlockBlock.box((double)3.2, (double)0.0, (double)0.0, (double)6.8, (double)2.02, (double)16.0), (VoxelShape)BaguetteBlockBlock.box((double)9.2, (double)0.0, (double)0.0, (double)12.8, (double)2.02, (double)16.0));
                case EAST -> Shapes.or((VoxelShape)BaguetteBlockBlock.box((double)0.0, (double)0.0, (double)3.2, (double)16.0, (double)2.02, (double)6.8), (VoxelShape)BaguetteBlockBlock.box((double)0.0, (double)0.0, (double)9.2, (double)16.0, (double)2.02, (double)12.8));
                case WEST -> Shapes.or((VoxelShape)BaguetteBlockBlock.box((double)0.0, (double)0.0, (double)9.2, (double)16.0, (double)2.02, (double)12.8), (VoxelShape)BaguetteBlockBlock.box((double)0.0, (double)0.0, (double)3.2, (double)16.0, (double)2.02, (double)6.8));
            };
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 2) {
            return switch ((Direction)state.getValue((Property)FACING)) {
                default -> Shapes.or((VoxelShape)BaguetteBlockBlock.box((double)9.2, (double)0.0, (double)0.0, (double)12.8, (double)2.02, (double)16.0), (VoxelShape[])new VoxelShape[]{BaguetteBlockBlock.box((double)3.2, (double)0.0, (double)0.0, (double)6.8, (double)2.02, (double)16.0), BaguetteBlockBlock.box((double)6.2, (double)2.0, (double)0.0, (double)9.8, (double)4.02, (double)16.0)});
                case NORTH -> Shapes.or((VoxelShape)BaguetteBlockBlock.box((double)3.2, (double)0.0, (double)0.0, (double)6.8, (double)2.02, (double)16.0), (VoxelShape[])new VoxelShape[]{BaguetteBlockBlock.box((double)9.2, (double)0.0, (double)0.0, (double)12.8, (double)2.02, (double)16.0), BaguetteBlockBlock.box((double)6.2, (double)2.0, (double)0.0, (double)9.8, (double)4.02, (double)16.0)});
                case EAST -> Shapes.or((VoxelShape)BaguetteBlockBlock.box((double)0.0, (double)0.0, (double)3.2, (double)16.0, (double)2.02, (double)6.8), (VoxelShape[])new VoxelShape[]{BaguetteBlockBlock.box((double)0.0, (double)0.0, (double)9.2, (double)16.0, (double)2.02, (double)12.8), BaguetteBlockBlock.box((double)0.0, (double)2.0, (double)6.2, (double)16.0, (double)4.02, (double)9.8)});
                case WEST -> Shapes.or((VoxelShape)BaguetteBlockBlock.box((double)0.0, (double)0.0, (double)9.2, (double)16.0, (double)2.02, (double)12.8), (VoxelShape[])new VoxelShape[]{BaguetteBlockBlock.box((double)0.0, (double)0.0, (double)3.2, (double)16.0, (double)2.02, (double)6.8), BaguetteBlockBlock.box((double)0.0, (double)2.0, (double)6.2, (double)16.0, (double)4.02, (double)9.8)});
            };
        }
        return switch ((Direction)state.getValue((Property)FACING)) {
            default -> BaguetteBlockBlock.box((double)6.2, (double)0.0, (double)0.0, (double)9.8, (double)2.02, (double)16.0);
            case NORTH -> BaguetteBlockBlock.box((double)6.2, (double)0.0, (double)0.0, (double)9.8, (double)2.02, (double)16.0);
            case EAST -> BaguetteBlockBlock.box((double)0.0, (double)0.0, (double)6.2, (double)16.0, (double)2.02, (double)9.8);
            case WEST -> BaguetteBlockBlock.box((double)0.0, (double)0.0, (double)6.2, (double)16.0, (double)2.02, (double)9.8);
        };
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(new Property[]{FACING, BLOCKSTATE});
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return (BlockState)super.getStateForPlacement(context).setValue((Property)FACING, context.getHorizontalDirection().getOpposite());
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

    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor world, BlockPos currentPos, BlockPos facingPos) {
        return !state.canSurvive((LevelReader)world, currentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, facing, facingState, world, currentPos, facingPos);
    }

    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter world, BlockPos pos, Player player) {
        return new ItemStack((ItemLike)ItemsPlain.BAGUETTE.get());
    }
}

