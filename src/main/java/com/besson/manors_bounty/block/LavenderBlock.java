package com.besson.manors_bounty.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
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
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class LavenderBlock
extends BushBlock
implements BonemealableBlock {
    public static final IntegerProperty COLOR = IntegerProperty.create((String)"color", (int)0, (int)2);
    public static final IntegerProperty STAGE = IntegerProperty.create((String)"stage", (int)0, (int)2);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    private static final VoxelShape SHAPE_NARROW = Block.box((double)4.0, (double)0.0, (double)4.0, (double)12.0, (double)18.0, (double)12.0);
    private static final VoxelShape SHAPE_MEDIUM = Block.box((double)3.0, (double)0.0, (double)3.0, (double)13.0, (double)18.0, (double)13.0);
    private static final VoxelShape SHAPE_WIDE = Block.box((double)2.0, (double)0.0, (double)2.0, (double)14.0, (double)18.0, (double)14.0);

    public LavenderBlock() {
        super(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).sound(SoundType.GRASS).instabreak().noCollission().noOcclusion().pushReaction(PushReaction.DESTROY).offsetType(BlockBehaviour.OffsetType.XZ));
        this.registerDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)COLOR, Integer.valueOf(0))).setValue((Property)STAGE, Integer.valueOf(0))).setValue((Property)FACING, Direction.NORTH));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{COLOR, STAGE, FACING});
    }

    protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return state.is(BlockTags.create((ResourceLocation)ResourceLocation.fromNamespaceAndPath("minecraft", "dirt")));
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        VoxelShape shape = switch ((Integer)state.getValue((Property)STAGE)) {
            case 1 -> SHAPE_MEDIUM;
            case 2 -> SHAPE_WIDE;
            default -> SHAPE_NARROW;
        };
        Vec3 offset = state.getOffset(world, pos);
        return shape.move(offset.x, offset.y, offset.z);
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState existing = context.getLevel().getBlockState(context.getClickedPos());
        if (existing.is((Block)this)) {
            int stage = (Integer)existing.getValue((Property)STAGE);
            if (stage < 2) {
                return (BlockState)existing.setValue((Property)STAGE, Integer.valueOf(stage + 1));
            }
            return null;
        }
        int color = context.getLevel().getRandom().nextInt(3);
        return (BlockState)((BlockState)this.defaultBlockState().setValue((Property)COLOR, Integer.valueOf(color))).setValue((Property)FACING, context.getHorizontalDirection().getOpposite());
    }

    public boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        if (context.getItemInHand().is(this.asItem()) && (Integer)state.getValue((Property)STAGE) < 2) {
            return true;
        }
        return super.canBeReplaced(state, context);
    }

    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state, boolean isClient) {
        return (Integer)state.getValue((Property)STAGE) < 2;
    }

    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        world.setBlock(pos, (BlockState)state.setValue((Property)STAGE, Integer.valueOf((Integer)state.getValue((Property)STAGE) + 1)), 2);
    }

    public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (player.getItemInHand(hand).is(Items.SHEARS)) {
            int stage = (Integer)state.getValue((Property)STAGE);
            if (!world.isClientSide) {
                if (stage > 0) {
                    world.setBlock(pos, (BlockState)state.setValue((Property)STAGE, Integer.valueOf(stage - 1)), 2);
                } else {
                    world.removeBlock(pos, false);
                }
                if (world instanceof ServerLevel) {
                    ServerLevel serverLevel = (ServerLevel)world;
                    ItemEntity drop = new ItemEntity((Level)serverLevel, (double)pos.getX() + 0.5, (double)pos.getY() + 0.5, (double)pos.getZ() + 0.5, new ItemStack((ItemLike)this));
                    drop.setPickUpDelay(10);
                    serverLevel.addFreshEntity((Entity)drop);
                }
                world.playSound(null, pos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0f, 1.0f);
            }
            return InteractionResult.sidedSuccess((boolean)world.isClientSide);
        }
        return InteractionResult.PASS;
    }

    public BlockState rotate(BlockState state, Rotation rot) {
        return (BlockState)state.setValue((Property)FACING, rot.rotate((Direction)state.getValue((Property)FACING)));
    }

    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation((Direction)state.getValue((Property)FACING)));
    }
}

