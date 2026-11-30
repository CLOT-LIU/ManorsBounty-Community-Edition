package com.besson.manors_bounty.block;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModBlockEntities;
import com.besson.manors_bounty.procedures.BigPiePlaceProcedure;
import com.besson.manors_bounty.procedures.CherriesPieRightClickProcedure;
import com.besson.manors_bounty.procedures.DownBlockPlaceCheckProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CherriesPieBlock
extends BaseEntityBlock
implements EntityBlock {
    public static final IntegerProperty BLOCKSTATE = IntegerProperty.create((String)"blockstate", (int)0, (int)4);
    public static final IntegerProperty ANIMATION = IntegerProperty.create((String)"animation", (int)0, (int)1);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public CherriesPieBlock() {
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
                if ((Integer)s.getValue(BLOCKSTATE) == 4) {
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
        return ((BlockEntityType)ManorsBountyModBlockEntities.CHERRIES_PIE.get()).create(blockPos, blockState);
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
                default -> CherriesPieBlock.box((double)0.0, (double)0.0, (double)0.0, (double)13.0, (double)6.0, (double)13.0);
                case NORTH -> CherriesPieBlock.box((double)3.0, (double)0.0, (double)3.0, (double)16.0, (double)6.0, (double)16.0);
                case EAST -> CherriesPieBlock.box((double)0.0, (double)0.0, (double)3.0, (double)13.0, (double)6.0, (double)16.0);
                case WEST -> CherriesPieBlock.box((double)3.0, (double)0.0, (double)0.0, (double)16.0, (double)6.0, (double)13.0);
            };
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 2) {
            return switch ((Direction)state.getValue((Property)FACING)) {
                default -> CherriesPieBlock.box((double)3.0, (double)0.0, (double)0.0, (double)16.0, (double)6.0, (double)13.0);
                case NORTH -> CherriesPieBlock.box((double)0.0, (double)0.0, (double)3.0, (double)13.0, (double)6.0, (double)16.0);
                case EAST -> CherriesPieBlock.box((double)0.0, (double)0.0, (double)0.0, (double)13.0, (double)6.0, (double)13.0);
                case WEST -> CherriesPieBlock.box((double)3.0, (double)0.0, (double)3.0, (double)16.0, (double)6.0, (double)16.0);
            };
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 3) {
            return switch ((Direction)state.getValue((Property)FACING)) {
                default -> CherriesPieBlock.box((double)0.0, (double)0.0, (double)3.0, (double)13.0, (double)6.0, (double)16.0);
                case NORTH -> CherriesPieBlock.box((double)3.0, (double)0.0, (double)0.0, (double)16.0, (double)6.0, (double)13.0);
                case EAST -> CherriesPieBlock.box((double)3.0, (double)0.0, (double)3.0, (double)16.0, (double)6.0, (double)16.0);
                case WEST -> CherriesPieBlock.box((double)0.0, (double)0.0, (double)0.0, (double)13.0, (double)6.0, (double)13.0);
            };
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 4) {
            return switch ((Direction)state.getValue((Property)FACING)) {
                default -> CherriesPieBlock.box((double)3.0, (double)0.0, (double)3.0, (double)16.0, (double)6.0, (double)16.0);
                case NORTH -> CherriesPieBlock.box((double)0.0, (double)0.0, (double)0.0, (double)13.0, (double)6.0, (double)13.0);
                case EAST -> CherriesPieBlock.box((double)3.0, (double)0.0, (double)0.0, (double)16.0, (double)6.0, (double)13.0);
                case WEST -> CherriesPieBlock.box((double)0.0, (double)0.0, (double)3.0, (double)13.0, (double)6.0, (double)16.0);
            };
        }
        return switch ((Direction)state.getValue((Property)FACING)) {
            default -> CherriesPieBlock.box((double)2.0, (double)0.0, (double)2.0, (double)15.0, (double)6.0, (double)15.0);
            case NORTH -> CherriesPieBlock.box((double)1.0, (double)0.0, (double)1.0, (double)14.0, (double)6.0, (double)14.0);
            case EAST -> CherriesPieBlock.box((double)2.0, (double)0.0, (double)1.0, (double)15.0, (double)6.0, (double)14.0);
            case WEST -> CherriesPieBlock.box((double)1.0, (double)0.0, (double)2.0, (double)14.0, (double)6.0, (double)15.0);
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

    public void setPlacedBy(Level world, BlockPos pos, BlockState blockstate, LivingEntity entity, ItemStack itemstack) {
        super.setPlacedBy(world, pos, blockstate, entity, itemstack);
        BigPiePlaceProcedure.execute((LevelAccessor)world, pos.getX(), pos.getY(), pos.getZ(), blockstate, entity);
    }

    public InteractionResult use(BlockState blockstate, Level world, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
        super.use(blockstate, world, pos, entity, hand, hit);
        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();
        double hitX = hit.getLocation().x;
        double hitY = hit.getLocation().y;
        double hitZ = hit.getLocation().z;
        Direction direction = hit.getDirection();
        CherriesPieRightClickProcedure.execute((LevelAccessor)world, x, y, z, blockstate, entity);
        return InteractionResult.SUCCESS;
    }
}

