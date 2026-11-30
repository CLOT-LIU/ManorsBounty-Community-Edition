package com.besson.manors_bounty;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.PlantType;
import net.minecraftforge.event.ForgeEventFactory;

public abstract class DoubleCropBlock
extends DoublePlantBlock
implements BonemealableBlock {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_7;

    protected abstract VoxelShape[] getLowerShapes();

    protected abstract VoxelShape[] getUpperShapes();

    protected abstract ItemStack getSeedItem();

    public abstract int getMaxAge();

    public abstract int getDoubleAge();

    public DoubleCropBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.CROP).instabreak().noCollission().noOcclusion().randomTicks().pushReaction(PushReaction.DESTROY));
    }

    public PlantType getPlantType(BlockGetter world, BlockPos pos) {
        return PlantType.CROP;
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{AGE});
        super.createBlockStateDefinition(builder);
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState();
    }

    public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity entity, ItemStack stack) {
    }

    public boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return false;
    }

    protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return state.is(Blocks.FARMLAND);
    }

    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        if (!this.isLower(state)) {
            return super.canSurvive(state, world, pos);
        }
        BlockPos below = pos.below();
        boolean isSoil = this.mayPlaceOn(world.getBlockState(below), (BlockGetter)world, below);
        if (state.getBlock() == this) {
            isSoil = world.getBlockState(below).canSustainPlant((BlockGetter)world, below, Direction.UP, (IPlantable)this);
        }
        return isSoil && DoubleCropBlock.hasEnoughLight(world, pos) && ((Integer)state.getValue((Property)AGE) < this.getDoubleAge() || this.isUpper(world.getBlockState(pos.above())));
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if (state.getValue((Property)HALF) == DoubleBlockHalf.UPPER) {
            VoxelShape[] upper = this.getUpperShapes();
            return upper[Math.min(Math.max(0, (Integer)state.getValue((Property)AGE) - this.getDoubleAge()), upper.length - 1)];
        }
        return this.getLowerShapes()[(Integer)state.getValue((Property)AGE)];
    }

    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        return !state.canSurvive((LevelReader)world, pos) ? Blocks.AIR.defaultBlockState() : state;
    }

    public void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
        if (entity instanceof Ravager && ForgeEventFactory.getMobGriefingEvent((Level)world, entity)) {
            world.destroyBlock(pos, true, entity);
        }
        super.entityInside(state, world, pos, entity);
    }

    public int getHarvestAge() {
        return this.getDoubleAge() + 1;
    }

    public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if ((Integer)state.getValue((Property)AGE) >= this.getMaxAge()) {
            BlockPos lowerPos = state.getValue((Property)HALF) == DoubleBlockHalf.LOWER ? pos : pos.below();
            BlockPos upperPos = lowerPos.above();
            BlockState lowerState = world.getBlockState(lowerPos);
            if (!world.isClientSide && lowerState.is((Block)this) && lowerState.getValue((Property)HALF) == DoubleBlockHalf.LOWER) {
                if (world instanceof ServerLevel) {
                    ServerLevel serverLevel = (ServerLevel)world;
                    LootParams.Builder builder = new LootParams.Builder(serverLevel).withParameter(LootContextParams.ORIGIN, lowerPos.getCenter()).withParameter(LootContextParams.BLOCK_STATE, lowerState).withOptionalParameter(LootContextParams.THIS_ENTITY, player).withParameter(LootContextParams.TOOL, ItemStack.EMPTY);
                    for (ItemStack drop : lowerState.getDrops(builder)) {
                        Block.popResource((Level)world, (BlockPos)upperPos, (ItemStack)drop);
                    }
                }
                int harvestAge = this.getHarvestAge();
                world.setBlock(lowerPos, (BlockState)lowerState.setValue((Property)AGE, Integer.valueOf(harvestAge)), 2);
                world.setBlock(upperPos, (BlockState)world.getBlockState(upperPos).setValue((Property)AGE, Integer.valueOf(harvestAge)), 3);
                world.playSound(null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0f, 1.0f);
            }
            return InteractionResult.sidedSuccess((boolean)world.isClientSide);
        }
        return InteractionResult.PASS;
    }

    private boolean isMaxAge(BlockState state) {
        return (Integer)state.getValue((Property)AGE) >= this.getMaxAge();
    }

    public boolean isRandomlyTicking(BlockState state) {
        return state.getValue((Property)HALF) == DoubleBlockHalf.LOWER && !this.isMaxAge(state);
    }

    public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (!world.isAreaLoaded(pos, 1)) {
            return;
        }
        float f = CropBlock.getGrowthSpeed((Block)this, (BlockGetter)world, (BlockPos)pos);
        if (ForgeHooks.onCropsGrowPre((Level)world, (BlockPos)pos, (BlockState)state, (random.nextInt((int)(25.0f / f) + 1) == 0 ? 1 : 0) != 0)) {
            this.grow(world, state, pos, 1);
            ForgeHooks.onCropsGrowPost((Level)world, (BlockPos)pos, (BlockState)state);
        }
    }

    protected void grow(ServerLevel world, BlockState state, BlockPos pos, int amount) {
        int newAge = Math.min((Integer)state.getValue((Property)AGE) + amount, this.getMaxAge());
        if (this.canGrow((LevelReader)world, pos, state, newAge)) {
            world.setBlock(pos, (BlockState)state.setValue((Property)AGE, Integer.valueOf(newAge)), 2);
            if (newAge >= this.getDoubleAge()) {
                BlockPos abovePos = pos.above();
                world.setBlock(abovePos, DoubleCropBlock.copyWaterloggedFrom((LevelReader)world, (BlockPos)abovePos, (BlockState)((BlockState)((BlockState)this.defaultBlockState().setValue((Property)AGE, Integer.valueOf(newAge))).setValue((Property)HALF, DoubleBlockHalf.UPPER))), 3);
            }
        }
    }

    private boolean canGrow(LevelReader world, BlockPos pos, BlockState state, int newAge) {
        return !this.isMaxAge(state) && DoubleCropBlock.hasEnoughLight(world, pos) && (newAge < this.getDoubleAge() || this.canReplace(world, pos.above()));
    }

    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state, boolean isClient) {
        PosAndState lower = this.getLowerHalf(world, pos, state);
        return lower != null && this.canGrow(world, lower.pos, lower.state, (Integer)lower.state.getValue((Property)AGE) + 1);
    }

    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        PosAndState lower = this.getLowerHalf((LevelReader)world, pos, state);
        if (lower != null) {
            this.grow(world, lower.state, lower.pos, 1);
        }
    }

    public ItemStack getCloneItemStack(BlockGetter world, BlockPos pos, BlockState state) {
        return this.getSeedItem();
    }

    private static boolean hasEnoughLight(LevelReader world, BlockPos pos) {
        return world.getRawBrightness(pos, 0) >= 8 || world.canSeeSky(pos);
    }

    private boolean canReplace(LevelReader world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        return state.isAir() || state.is((Block)this);
    }

    private boolean isLower(BlockState state) {
        return state.is((Block)this) && state.getValue((Property)HALF) == DoubleBlockHalf.LOWER;
    }

    private boolean isUpper(BlockState state) {
        return state.is((Block)this) && state.getValue((Property)HALF) == DoubleBlockHalf.UPPER;
    }

    @Nullable
    private PosAndState getLowerHalf(LevelReader world, BlockPos pos, BlockState state) {
        if (state.is((Block)this) && state.getValue((Property)HALF) == DoubleBlockHalf.LOWER) {
            return new PosAndState(pos, state);
        }
        BlockState below = world.getBlockState(pos.below());
        return below.is((Block)this) && below.getValue((Property)HALF) == DoubleBlockHalf.LOWER ? new PosAndState(pos.below(), below) : null;
    }

    private record PosAndState(BlockPos pos, BlockState state) {
    }
}

