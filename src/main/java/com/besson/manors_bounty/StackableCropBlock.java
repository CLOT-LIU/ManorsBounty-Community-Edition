package com.besson.manors_bounty;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.PlantType;
import net.minecraftforge.common.extensions.IForgeBlock;
import net.minecraftforge.event.ForgeEventFactory;

public abstract class StackableCropBlock
extends BushBlock
implements BonemealableBlock {
    public static final BooleanProperty TOP = BooleanProperty.create((String)"top");

    protected abstract IntegerProperty getAgeProperty();

    protected abstract ItemStack getSeedItem();

    public abstract int getMaxAge();

    protected abstract VoxelShape getShapeForState(int var1, boolean var2);

    protected abstract float getGrowthChance();

    public StackableCropBlock() {
        this(BlockBehaviour.Properties.of().sound(SoundType.CROP).instabreak().noCollission().noOcclusion().randomTicks().pushReaction(PushReaction.DESTROY));
    }

    public StackableCropBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)this.getAgeProperty(), Integer.valueOf(0))).setValue((Property)TOP, Boolean.valueOf(true)));
    }

    public PlantType getPlantType(BlockGetter world, BlockPos pos) {
        return PlantType.CROP;
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{this.getAgeProperty(), TOP});
    }

    protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return state.is(Blocks.FARMLAND);
    }

    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        BlockState below = world.getBlockState(pos.below());
        if (world.getBlockState(pos).getBlock() == this) {
            if (below.is((Block)this)) {
                return true;
            }
            return below.canSustainPlant((BlockGetter)world, pos.below(), Direction.UP, (IPlantable)this);
        }
        boolean isSoil = this.mayPlaceOn(below, (BlockGetter)world, pos.below());
        if (!isSoil && below.getBlock() instanceof IForgeBlock) {
            isSoil = below.canSustainPlant((BlockGetter)world, pos.below(), Direction.UP, (IPlantable)this);
            if (below.is((Block)this)) {
                isSoil = false;
            }
        }
        return isSoil;
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return this.getShapeForState((Integer)state.getValue((Property)this.getAgeProperty()), (Boolean)state.getValue((Property)TOP));
    }

    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        if (!state.canSurvive((LevelReader)world, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        if (direction == Direction.UP) {
            boolean isTop = !neighborState.is((Block)this);
            return (BlockState)state.setValue((Property)TOP, Boolean.valueOf(isTop));
        }
        return state;
    }

    public void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
        if (entity instanceof Ravager && ForgeEventFactory.getMobGriefingEvent((Level)world, entity)) {
            world.destroyBlock(pos, true, entity);
        }
        super.entityInside(state, world, pos, entity);
    }

    public boolean isRandomlyTicking(BlockState state) {
        return (Boolean)state.getValue((Property)TOP) != false && (Integer)state.getValue((Property)this.getAgeProperty()) < this.getMaxAge();
    }

    public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (!world.isAreaLoaded(pos, 1)) {
            return;
        }
        if (((Boolean)state.getValue((Property)TOP)).booleanValue() && (Integer)state.getValue((Property)this.getAgeProperty()) < this.getMaxAge() && random.nextFloat() < this.getGrowthChance()) {
            this.grow(world, state, pos);
        }
    }

    protected void grow(ServerLevel world, BlockState state, BlockPos pos) {
        BlockPos abovePos = pos.above();
        if (!world.getBlockState(abovePos).canBeReplaced()) {
            return;
        }
        int currentAge = (Integer)state.getValue((Property)this.getAgeProperty());
        world.setBlock(pos, (BlockState)state.setValue((Property)TOP, Boolean.valueOf(false)), 2);
        world.setBlock(abovePos, (BlockState)((BlockState)this.defaultBlockState().setValue((Property)this.getAgeProperty(), Integer.valueOf(currentAge + 1))).setValue((Property)TOP, Boolean.valueOf(true)), 3);
    }

    @Nullable
    private BlockPos findTop(LevelReader world, BlockPos pos) {
        BlockPos current = pos;
        while (world.getBlockState(current).is((Block)this)) {
            if (((Boolean)world.getBlockState(current).getValue((Property)TOP)).booleanValue()) {
                return current;
            }
            if ((current = current.above()).getY() <= pos.getY() + this.getMaxAge()) continue;
            break;
        }
        return null;
    }

    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state, boolean isClient) {
        BlockPos topPos = this.findTop(world, pos);
        if (topPos == null) {
            return false;
        }
        return world.getBlockState(topPos.above()).canBeReplaced();
    }

    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        BlockPos topPos = this.findTop((LevelReader)world, pos);
        if (topPos != null) {
            BlockState topState = world.getBlockState(topPos);
            BlockPos abovePos = topPos.above();
            if (!world.getBlockState(abovePos).canBeReplaced()) {
                return;
            }
            int newAge = Math.min((Integer)topState.getValue((Property)this.getAgeProperty()) + 1, this.getMaxAge());
            world.setBlock(topPos, (BlockState)topState.setValue((Property)TOP, Boolean.valueOf(false)), 2);
            world.setBlock(abovePos, (BlockState)((BlockState)this.defaultBlockState().setValue((Property)this.getAgeProperty(), Integer.valueOf(newAge))).setValue((Property)TOP, Boolean.valueOf(true)), 3);
        }
    }

    public ItemStack getCloneItemStack(BlockGetter world, BlockPos pos, BlockState state) {
        return this.getSeedItem();
    }
}

