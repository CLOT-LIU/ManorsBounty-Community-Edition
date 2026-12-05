package com.besson.manors_bounty.block;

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
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.ItemsFood;

public class CranberryMuffinBlockBlock
extends BaseEntityBlock
implements EntityBlock {
    public static final IntegerProperty BLOCKSTATE = IntegerProperty.create((String)"blockstate", (int)0, (int)3);
    public static final IntegerProperty ANIMATION = IntegerProperty.create((String)"animation", (int)0, (int)1);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public CranberryMuffinBlockBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.WOOL).strength(0.2f).lightLevel(s -> {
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
            }).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
        this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)FACING, Direction.NORTH));
    }

    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return ((BlockEntityType)ManorsBountyModBlockEntities.CRANBERRY_MUFFIN_BLOCK.get()).create(blockPos, blockState);
    }

    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 1) {
            return switch ((Direction)state.getValue((Property)FACING)) {
                default -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)8.5, (double)0.0, (double)8.5, (double)13.5, (double)7.5, (double)13.5), (VoxelShape)CranberryMuffinBlockBlock.box((double)2.5, (double)0.0, (double)2.5, (double)7.5, (double)7.5, (double)7.5));
                case NORTH -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)2.5, (double)0.0, (double)2.5, (double)7.5, (double)7.5, (double)7.5), (VoxelShape)CranberryMuffinBlockBlock.box((double)8.5, (double)0.0, (double)8.5, (double)13.5, (double)7.5, (double)13.5));
                case EAST -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)8.5, (double)0.0, (double)2.5, (double)13.5, (double)7.5, (double)7.5), (VoxelShape)CranberryMuffinBlockBlock.box((double)2.5, (double)0.0, (double)8.5, (double)7.5, (double)7.5, (double)13.5));
                case WEST -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)2.5, (double)0.0, (double)8.5, (double)7.5, (double)7.5, (double)13.5), (VoxelShape)CranberryMuffinBlockBlock.box((double)8.5, (double)0.0, (double)2.5, (double)13.5, (double)7.5, (double)7.5));
            };
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 2) {
            return switch ((Direction)state.getValue((Property)FACING)) {
                default -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)9.5, (double)0.0, (double)4.5, (double)14.5, (double)7.5, (double)9.5), (VoxelShape[])new VoxelShape[]{CranberryMuffinBlockBlock.box((double)1.6, (double)0.0, (double)1.9, (double)7.1, (double)7.5, (double)6.9), CranberryMuffinBlockBlock.box((double)3.5, (double)0.0, (double)9.5, (double)8.5, (double)7.5, (double)14.5)});
                case NORTH -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)1.5, (double)0.0, (double)6.5, (double)6.5, (double)7.5, (double)11.5), (VoxelShape[])new VoxelShape[]{CranberryMuffinBlockBlock.box((double)8.9, (double)0.0, (double)9.1, (double)14.4, (double)7.5, (double)14.1), CranberryMuffinBlockBlock.box((double)7.5, (double)0.0, (double)1.5, (double)12.5, (double)7.5, (double)6.5)});
                case EAST -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)4.5, (double)0.0, (double)1.5, (double)9.5, (double)7.5, (double)6.5), (VoxelShape[])new VoxelShape[]{CranberryMuffinBlockBlock.box((double)1.9, (double)0.0, (double)8.9, (double)6.9, (double)7.5, (double)14.4), CranberryMuffinBlockBlock.box((double)9.5, (double)0.0, (double)7.5, (double)14.5, (double)7.5, (double)12.5)});
                case WEST -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)6.5, (double)0.0, (double)9.5, (double)11.5, (double)7.5, (double)14.5), (VoxelShape[])new VoxelShape[]{CranberryMuffinBlockBlock.box((double)9.1, (double)0.0, (double)1.6, (double)14.1, (double)7.5, (double)7.1), CranberryMuffinBlockBlock.box((double)1.5, (double)0.0, (double)3.5, (double)6.5, (double)7.5, (double)8.5)});
            };
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 3) {
            return switch ((Direction)state.getValue((Property)FACING)) {
                default -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)9.5, (double)0.0, (double)4.5, (double)14.5, (double)7.5, (double)9.5), (VoxelShape[])new VoxelShape[]{CranberryMuffinBlockBlock.box((double)1.6, (double)0.0, (double)1.9, (double)7.1, (double)7.5, (double)6.9), CranberryMuffinBlockBlock.box((double)3.5, (double)0.0, (double)9.5, (double)8.5, (double)7.5, (double)14.5), CranberryMuffinBlockBlock.box((double)5.5, (double)7.5, (double)5.5, (double)10.5, (double)15.0, (double)10.5)});
                case NORTH -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)1.5, (double)0.0, (double)6.5, (double)6.5, (double)7.5, (double)11.5), (VoxelShape[])new VoxelShape[]{CranberryMuffinBlockBlock.box((double)8.9, (double)0.0, (double)9.1, (double)14.4, (double)7.5, (double)14.1), CranberryMuffinBlockBlock.box((double)7.5, (double)0.0, (double)1.5, (double)12.5, (double)7.5, (double)6.5), CranberryMuffinBlockBlock.box((double)5.5, (double)7.5, (double)5.5, (double)10.5, (double)15.0, (double)10.5)});
                case EAST -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)4.5, (double)0.0, (double)1.5, (double)9.5, (double)7.5, (double)6.5), (VoxelShape[])new VoxelShape[]{CranberryMuffinBlockBlock.box((double)1.9, (double)0.0, (double)8.9, (double)6.9, (double)7.5, (double)14.4), CranberryMuffinBlockBlock.box((double)9.5, (double)0.0, (double)7.5, (double)14.5, (double)7.5, (double)12.5), CranberryMuffinBlockBlock.box((double)5.5, (double)7.5, (double)5.5, (double)10.5, (double)15.0, (double)10.5)});
                case WEST -> Shapes.or((VoxelShape)CranberryMuffinBlockBlock.box((double)6.5, (double)0.0, (double)9.5, (double)11.5, (double)7.5, (double)14.5), (VoxelShape[])new VoxelShape[]{CranberryMuffinBlockBlock.box((double)9.1, (double)0.0, (double)1.6, (double)14.1, (double)7.5, (double)7.1), CranberryMuffinBlockBlock.box((double)1.5, (double)0.0, (double)3.5, (double)6.5, (double)7.5, (double)8.5), CranberryMuffinBlockBlock.box((double)5.5, (double)7.5, (double)5.5, (double)10.5, (double)15.0, (double)10.5)});
            };
        }
        return switch ((Direction)state.getValue((Property)FACING)) {
            default -> CranberryMuffinBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)7.5, (double)10.5);
            case NORTH -> CranberryMuffinBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)7.5, (double)10.5);
            case EAST -> CranberryMuffinBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)7.5, (double)10.5);
            case WEST -> CranberryMuffinBlockBlock.box((double)5.5, (double)0.0, (double)5.5, (double)10.5, (double)7.5, (double)10.5);
        };
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{ANIMATION, FACING, BLOCKSTATE});
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return (BlockState)this.defaultBlockState().setValue((Property)FACING, context.getHorizontalDirection().getOpposite());
    }

    public BlockState rotate(BlockState state, Rotation rot) {
        return (BlockState)state.setValue((Property)FACING, rot.rotate((Direction)state.getValue((Property)FACING)));
    }

    public BlockState mirror(BlockState state, Mirror mirrorIn) {
        return state.rotate(mirrorIn.getRotation((Direction)state.getValue((Property)FACING)));
    }

    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter world, BlockPos pos, Player player) {
        return new ItemStack((ItemLike)ItemsFood.CRANBERRY_MUFFIN.get());
    }
}

