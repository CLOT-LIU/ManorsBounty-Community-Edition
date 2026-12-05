package com.besson.manors_bounty.block;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModBlockEntities;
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
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.ItemsFood;

public class HakutoTeaBlockBlock
extends BaseEntityBlock
implements EntityBlock {
    public static final IntegerProperty ANIMATION = IntegerProperty.create((String)"animation", (int)0, (int)1);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public HakutoTeaBlockBlock() {
        super(BlockBehaviour.Properties.of().strength(0.2f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
        this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)FACING, Direction.NORTH));
    }

    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return ((BlockEntityType)ManorsBountyModBlockEntities.HAKUTO_TEA_BLOCK.get()).create(blockPos, blockState);
    }

    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return switch ((Direction)state.getValue((Property)FACING)) {
            default -> Shapes.or((VoxelShape)HakutoTeaBlockBlock.box((double)3.5, (double)0.0, (double)3.5, (double)12.5, (double)1.0, (double)12.5), (VoxelShape[])new VoxelShape[]{HakutoTeaBlockBlock.box((double)5.0, (double)1.0, (double)5.0, (double)11.0, (double)7.0, (double)11.0), HakutoTeaBlockBlock.box((double)9.5, (double)7.0, (double)10.5, (double)11.5, (double)9.0, (double)11.5), HakutoTeaBlockBlock.box((double)4.5, (double)7.0, (double)10.5, (double)6.5, (double)9.0, (double)11.5)});
            case NORTH -> Shapes.or((VoxelShape)HakutoTeaBlockBlock.box((double)3.5, (double)0.0, (double)3.5, (double)12.5, (double)1.0, (double)12.5), (VoxelShape[])new VoxelShape[]{HakutoTeaBlockBlock.box((double)5.0, (double)1.0, (double)5.0, (double)11.0, (double)7.0, (double)11.0), HakutoTeaBlockBlock.box((double)4.5, (double)7.0, (double)4.5, (double)6.5, (double)9.0, (double)5.5), HakutoTeaBlockBlock.box((double)9.5, (double)7.0, (double)4.5, (double)11.5, (double)9.0, (double)5.5)});
            case EAST -> Shapes.or((VoxelShape)HakutoTeaBlockBlock.box((double)3.5, (double)0.0, (double)3.5, (double)12.5, (double)1.0, (double)12.5), (VoxelShape[])new VoxelShape[]{HakutoTeaBlockBlock.box((double)5.0, (double)1.0, (double)5.0, (double)11.0, (double)7.0, (double)11.0), HakutoTeaBlockBlock.box((double)10.5, (double)7.0, (double)4.5, (double)11.5, (double)9.0, (double)6.5), HakutoTeaBlockBlock.box((double)10.5, (double)7.0, (double)9.5, (double)11.5, (double)9.0, (double)11.5)});
            case WEST -> Shapes.or((VoxelShape)HakutoTeaBlockBlock.box((double)3.5, (double)0.0, (double)3.5, (double)12.5, (double)1.0, (double)12.5), (VoxelShape[])new VoxelShape[]{HakutoTeaBlockBlock.box((double)5.0, (double)1.0, (double)5.0, (double)11.0, (double)7.0, (double)11.0), HakutoTeaBlockBlock.box((double)4.5, (double)7.0, (double)9.5, (double)5.5, (double)9.0, (double)11.5), HakutoTeaBlockBlock.box((double)4.5, (double)7.0, (double)4.5, (double)5.5, (double)9.0, (double)6.5)});
        };
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{ANIMATION, FACING});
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

    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter world, BlockPos pos, Player player) {
        return new ItemStack((ItemLike)ItemsFood.HAKUTO_TEA.get());
    }

    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        List dropsOriginal = super.getDrops(state, builder);
        if (!dropsOriginal.isEmpty()) {
            return dropsOriginal;
        }
        return Collections.singletonList(new ItemStack((ItemLike)ItemsFood.HAKUTO_TEA.get()));
    }
}

