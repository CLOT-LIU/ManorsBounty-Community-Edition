package com.besson.manors_bounty;

import com.besson.manors_bounty.FruitLeavesBlock;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public abstract class HangingFruitLeavesBlock
extends LeavesBlock
implements BonemealableBlock {
    public static final IntegerProperty AGE_7 = BlockStateProperties.AGE_7;
    public static final EnumProperty<FruitLeavesBlock.CanFruitProperty> CAN_FRUIT = EnumProperty.create((String)"can_fruit", FruitLeavesBlock.CanFruitProperty.class);
    public static final BooleanProperty RARE = BooleanProperty.create((String)"rare");

    protected abstract BlockState getFruitBlock();

    protected abstract ItemStack getRareDropItem();

    public HangingFruitLeavesBlock(MapColor mapColor, SoundType soundType) {
        super(BlockBehaviour.Properties.of().mapColor(mapColor).sound(soundType).strength(0.2f).lightLevel(s -> 0).noOcclusion().randomTicks().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false).ignitedByLava().isSuffocating((bs, br, bp) -> false).isViewBlocking((bs, br, bp) -> false));
        this.registerDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)AGE_7, Integer.valueOf(0))).setValue(CAN_FRUIT, FruitLeavesBlock.CanFruitProperty.UNINITIALIZED)).setValue((Property)RARE, Boolean.valueOf(false))).setValue((Property)PERSISTENT, Boolean.valueOf(false))).setValue((Property)DISTANCE, Integer.valueOf(7))).setValue((Property)WATERLOGGED, Boolean.valueOf(false)));
    }

    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(new Property[]{AGE_7, CAN_FRUIT, RARE});
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return (BlockState)((BlockState)((BlockState)super.getStateForPlacement(context).setValue((Property)AGE_7, Integer.valueOf(0))).setValue(CAN_FRUIT, FruitLeavesBlock.CanFruitProperty.UNINITIALIZED)).setValue((Property)RARE, Boolean.valueOf(false));
    }

    public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
        return 30;
    }

    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    public void neighborChanged(BlockState blockstate, Level world, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
        BlockPos belowPos;
        super.neighborChanged(blockstate, world, pos, neighborBlock, fromPos, moving);
        int age = (Integer)blockstate.getValue((Property)AGE_7);
        if (age > 1 && world.getBlockState(belowPos = pos.below()).getBlock() != this.getFruitBlock().getBlock()) {
            world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_7, Integer.valueOf(1)), 3);
        }
    }

    private void initCanFruit(LevelAccessor world, BlockPos pos) {
        double chance = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).fruit_tree_leaves_fruit_chance;
        FruitLeavesBlock.CanFruitProperty value = Math.random() < chance ? FruitLeavesBlock.CanFruitProperty.TRUE : FruitLeavesBlock.CanFruitProperty.FALSE;
        BlockState bs = world.getBlockState(pos);
        world.setBlock(pos, (BlockState)bs.setValue(CAN_FRUIT, value), 3);
    }

    public void randomTick(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
        super.randomTick(blockstate, world, pos, random);
        if (world.getBlockState(pos).getBlock() != this) {
            return;
        }
        blockstate = world.getBlockState(pos);
        if (((Boolean)blockstate.getValue((Property)PERSISTENT)).booleanValue()) {
            return;
        }
        if (blockstate.getValue(CAN_FRUIT) == FruitLeavesBlock.CanFruitProperty.UNINITIALIZED) {
            this.initCanFruit((LevelAccessor)world, pos);
            return;
        }
        if (blockstate.getValue(CAN_FRUIT) != FruitLeavesBlock.CanFruitProperty.TRUE) {
            return;
        }
        BlockPos belowPos = pos.below();
        BlockState belowState = world.getBlockState(belowPos);
        if (!belowState.canBeReplaced() && belowState.getBlock() != this.getFruitBlock().getBlock()) {
            return;
        }
        int age = (Integer)blockstate.getValue((Property)AGE_7);
        ManorsBountyModVariables.MapVariables vars = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world);
        if (age == 0) {
            if (Math.random() <= vars.fruit_tree_blossom) {
                this.performGrow((LevelAccessor)world, pos, blockstate);
            }
        } else if (age <= 5) {
            if (Math.random() <= vars.fruit_tree_fruit) {
                this.performGrow((LevelAccessor)world, pos, blockstate);
            }
        } else if (age == 7) {
            if (vars.fruit_tree_drop > 0.0) {
                if (Math.random() < vars.fruit_tree_drop) {
                    world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_7, Integer.valueOf(1)), 3);
                    world.setBlock(belowPos, Blocks.AIR.defaultBlockState(), 3);
                    ItemEntity entityToSpawn = new ItemEntity((Level)world, (double)pos.getX(), (double)(pos.getY() - 1), (double)pos.getZ(), this.getRareDropItem().copy());
                    entityToSpawn.setPickUpDelay(10);
                    world.addFreshEntity(entityToSpawn);
                }
            } else if (vars.fruit_tree_drop < 0.0) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_7, Integer.valueOf(1)), 3);
                world.setBlock(belowPos, Blocks.AIR.defaultBlockState(), 3);
            }
        }
    }

    public boolean isValidBonemealTarget(LevelReader worldIn, BlockPos pos, BlockState blockstate, boolean clientSide) {
        if (worldIn instanceof LevelAccessor) {
            LevelAccessor world = (LevelAccessor)worldIn;
            int age = (Integer)blockstate.getValue((Property)AGE_7);
            BlockPos belowPos = pos.below();
            BlockState belowState = world.getBlockState(belowPos);
            return age < 7 && (belowState.canBeReplaced() || belowState.getBlock() == this.getFruitBlock().getBlock());
        }
        return false;
    }

    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState blockstate) {
        return true;
    }

    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState blockstate) {
        this.performGrow((LevelAccessor)world, pos, blockstate);
    }

    private void performGrow(LevelAccessor world, BlockPos pos, BlockState blockstate) {
        if (blockstate.getValue(CAN_FRUIT) == FruitLeavesBlock.CanFruitProperty.UNINITIALIZED) {
            this.initCanFruit(world, pos);
            return;
        }
        if (!((Boolean)blockstate.getValue((Property)PERSISTENT)).booleanValue()) {
            int age = (Integer)blockstate.getValue((Property)AGE_7);
            if (age == 0) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_7, Integer.valueOf(1)), 3);
            } else if (age == 1) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_7, Integer.valueOf(3)), 3);
                world.setBlock(pos.below(), this.getFruitBlock(), 3);
            } else if (age == 3) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_7, Integer.valueOf(5)), 3);
                BlockState fruitBelow = world.getBlockState(pos.below());
                if (fruitBelow.getBlock() == this.getFruitBlock().getBlock()) {
                    world.setBlock(pos.below(), (BlockState)fruitBelow.setValue((Property)BlockStateProperties.AGE_2, Integer.valueOf(1)), 3);
                }
            } else if (age == 5) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_7, Integer.valueOf(7)), 3);
                BlockState fruitBelow = world.getBlockState(pos.below());
                if (fruitBelow.getBlock() == this.getFruitBlock().getBlock()) {
                    world.setBlock(pos.below(), (BlockState)fruitBelow.setValue((Property)BlockStateProperties.AGE_2, Integer.valueOf(2)), 3);
                }
            }
        } else {
            int age = (Integer)blockstate.getValue((Property)AGE_7);
            if (age == 0) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_7, Integer.valueOf(1)), 3);
            } else if (age == 1) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_7, Integer.valueOf(0)), 3);
            }
        }
    }
}

