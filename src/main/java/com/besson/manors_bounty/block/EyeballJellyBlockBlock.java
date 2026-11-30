package com.besson.manors_bounty.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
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

public class EyeballJellyBlockBlock
extends Block {
    public static final IntegerProperty BLOCKSTATE = IntegerProperty.create((String)"blockstate", (int)0, (int)3);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public EyeballJellyBlockBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.WOOL).instabreak().lightLevel(s -> {
                if ((Integer)s.getValue(BLOCKSTATE) == 1) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 2) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 3) {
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
                default -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)5.07086, (double)0.05, (double)6.55966, (double)7.77086, (double)2.75, (double)9.25966), (VoxelShape)EyeballJellyBlockBlock.box((double)8.0, (double)0.05, (double)5.5, (double)11.0, (double)2.75, (double)8.5));
                case NORTH -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)8.22914, (double)0.05, (double)6.74034, (double)10.92914, (double)2.75, (double)9.44034), (VoxelShape)EyeballJellyBlockBlock.box((double)5.0, (double)0.05, (double)7.5, (double)8.0, (double)2.75, (double)10.5));
                case EAST -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)6.55966, (double)0.05, (double)8.22914, (double)9.25966, (double)2.75, (double)10.92914), (VoxelShape)EyeballJellyBlockBlock.box((double)5.5, (double)0.05, (double)5.0, (double)8.5, (double)2.75, (double)8.0));
                case WEST -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)6.74034, (double)0.05, (double)5.07086, (double)9.44034, (double)2.75, (double)7.77086), (VoxelShape)EyeballJellyBlockBlock.box((double)7.5, (double)0.05, (double)8.0, (double)10.5, (double)2.75, (double)11.0));
            };
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 2) {
            return switch ((Direction)state.getValue((Property)FACING)) {
                default -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)4.82086, (double)0.05, (double)5.04508, (double)7.52086, (double)2.75, (double)7.74508), (VoxelShape[])new VoxelShape[]{EyeballJellyBlockBlock.box((double)8.5, (double)0.05, (double)4.5, (double)11.5, (double)2.75, (double)7.5), EyeballJellyBlockBlock.box((double)7.0, (double)0.05, (double)7.5, (double)10.0, (double)2.75, (double)10.5)});
                case NORTH -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)8.47914, (double)0.05, (double)8.25492, (double)11.17914, (double)2.75, (double)10.95492), (VoxelShape[])new VoxelShape[]{EyeballJellyBlockBlock.box((double)4.5, (double)0.05, (double)8.5, (double)7.5, (double)2.75, (double)11.5), EyeballJellyBlockBlock.box((double)6.0, (double)0.05, (double)5.5, (double)9.0, (double)2.75, (double)8.5)});
                case EAST -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)5.04508, (double)0.05, (double)8.47914, (double)7.74508, (double)2.75, (double)11.17914), (VoxelShape[])new VoxelShape[]{EyeballJellyBlockBlock.box((double)4.5, (double)0.05, (double)4.5, (double)7.5, (double)2.75, (double)7.5), EyeballJellyBlockBlock.box((double)7.5, (double)0.05, (double)6.0, (double)10.5, (double)2.75, (double)9.0)});
                case WEST -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)8.25492, (double)0.05, (double)4.82086, (double)10.95492, (double)2.75, (double)7.52086), (VoxelShape[])new VoxelShape[]{EyeballJellyBlockBlock.box((double)8.5, (double)0.05, (double)8.5, (double)11.5, (double)2.75, (double)11.5), EyeballJellyBlockBlock.box((double)5.5, (double)0.05, (double)7.0, (double)8.5, (double)2.75, (double)10.0)});
            };
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 3) {
            return switch ((Direction)state.getValue((Property)FACING)) {
                default -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)4.82086, (double)0.05, (double)5.04508, (double)7.52086, (double)2.75, (double)7.74508), (VoxelShape[])new VoxelShape[]{EyeballJellyBlockBlock.box((double)8.5, (double)0.05, (double)4.5, (double)11.5, (double)2.75, (double)7.5), EyeballJellyBlockBlock.box((double)7.0, (double)0.05, (double)7.5, (double)10.0, (double)2.75, (double)10.5), EyeballJellyBlockBlock.box((double)6.82086, (double)2.8, (double)6.04508, (double)9.52086, (double)5.5, (double)8.74508)});
                case NORTH -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)8.47914, (double)0.05, (double)8.25492, (double)11.17914, (double)2.75, (double)10.95492), (VoxelShape[])new VoxelShape[]{EyeballJellyBlockBlock.box((double)4.5, (double)0.05, (double)8.5, (double)7.5, (double)2.75, (double)11.5), EyeballJellyBlockBlock.box((double)6.0, (double)0.05, (double)5.5, (double)9.0, (double)2.75, (double)8.5), EyeballJellyBlockBlock.box((double)6.47914, (double)2.8, (double)7.25492, (double)9.17914, (double)5.5, (double)9.95492)});
                case EAST -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)5.04508, (double)0.05, (double)8.47914, (double)7.74508, (double)2.75, (double)11.17914), (VoxelShape[])new VoxelShape[]{EyeballJellyBlockBlock.box((double)4.5, (double)0.05, (double)4.5, (double)7.5, (double)2.75, (double)7.5), EyeballJellyBlockBlock.box((double)7.5, (double)0.05, (double)6.0, (double)10.5, (double)2.75, (double)9.0), EyeballJellyBlockBlock.box((double)6.04508, (double)2.8, (double)6.47914, (double)8.74508, (double)5.5, (double)9.17914)});
                case WEST -> Shapes.or((VoxelShape)EyeballJellyBlockBlock.box((double)8.25492, (double)0.05, (double)4.82086, (double)10.95492, (double)2.75, (double)7.52086), (VoxelShape[])new VoxelShape[]{EyeballJellyBlockBlock.box((double)8.5, (double)0.05, (double)8.5, (double)11.5, (double)2.75, (double)11.5), EyeballJellyBlockBlock.box((double)5.5, (double)0.05, (double)7.0, (double)8.5, (double)2.75, (double)10.0), EyeballJellyBlockBlock.box((double)7.25492, (double)2.8, (double)6.82086, (double)9.95492, (double)5.5, (double)9.52086)});
            };
        }
        return switch ((Direction)state.getValue((Property)FACING)) {
            default -> EyeballJellyBlockBlock.box((double)6.65, (double)0.05, (double)6.65, (double)9.35, (double)2.75, (double)9.35);
            case NORTH -> EyeballJellyBlockBlock.box((double)6.65, (double)0.05, (double)6.65, (double)9.35, (double)2.75, (double)9.35);
            case EAST -> EyeballJellyBlockBlock.box((double)6.65, (double)0.05, (double)6.65, (double)9.35, (double)2.75, (double)9.35);
            case WEST -> EyeballJellyBlockBlock.box((double)6.65, (double)0.05, (double)6.65, (double)9.35, (double)2.75, (double)9.35);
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

    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter world, BlockPos pos, Player player) {
        return ItemStack.EMPTY;
    }
}

