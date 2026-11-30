package com.besson.manors_bounty.block;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModBlockEntities;
import com.besson.manors_bounty.procedures.HoundstoothInfiniteCarpetTransProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class HoundstoothInfiniteCarpetBlock
extends BaseEntityBlock
implements SimpleWaterloggedBlock,
EntityBlock {
    public static final IntegerProperty BLOCKSTATE = IntegerProperty.create((String)"blockstate", (int)0, (int)15);
    public static final IntegerProperty ANIMATION = IntegerProperty.create((String)"animation", (int)0, (int)1);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public HoundstoothInfiniteCarpetBlock() {
        super(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).sound(SoundType.WOOL).strength(0.1f, 10.0f).lightLevel(s -> {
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
                if ((Integer)s.getValue(BLOCKSTATE) == 5) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 6) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 7) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 8) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 9) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 10) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 11) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 12) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 13) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 14) {
                    return 0;
                }
                if ((Integer)s.getValue(BLOCKSTATE) == 15) {
                    return 0;
                }
                return 0;
            }).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
        this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)WATERLOGGED, Boolean.valueOf(false)));
    }

    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return ((BlockEntityType)ManorsBountyModBlockEntities.HOUNDSTOOTH_INFINITE_CARPET.get()).create(blockPos, blockState);
    }

    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return state.getFluidState().isEmpty();
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 1) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 2) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 3) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 4) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 5) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 6) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 7) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 8) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 9) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 10) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 11) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 12) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 13) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 14) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        if ((Integer)state.getValue((Property)BLOCKSTATE) == 15) {
            return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
        }
        return HoundstoothInfiniteCarpetBlock.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)0.001, (double)16.0);
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{ANIMATION, WATERLOGGED, BLOCKSTATE});
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        boolean flag = context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER;
        return (BlockState)this.defaultBlockState().setValue((Property)WATERLOGGED, Boolean.valueOf(flag));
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

    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        List dropsOriginal = super.getDrops(state, builder);
        if (!dropsOriginal.isEmpty()) {
            return dropsOriginal;
        }
        return Collections.singletonList(new ItemStack((ItemLike)this, 1));
    }

    public void neighborChanged(BlockState blockstate, Level world, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
        super.neighborChanged(blockstate, world, pos, neighborBlock, fromPos, moving);
        HoundstoothInfiniteCarpetTransProcedure.execute((LevelAccessor)world, pos.getX(), pos.getY(), pos.getZ(), blockstate);
    }

    public void setPlacedBy(Level world, BlockPos pos, BlockState blockstate, LivingEntity entity, ItemStack itemstack) {
        super.setPlacedBy(world, pos, blockstate, entity, itemstack);
        HoundstoothInfiniteCarpetTransProcedure.execute((LevelAccessor)world, pos.getX(), pos.getY(), pos.getZ(), blockstate);
    }
}

