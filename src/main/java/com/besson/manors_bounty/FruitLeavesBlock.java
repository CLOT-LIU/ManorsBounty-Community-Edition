package com.besson.manors_bounty;

import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.registries.ForgeRegistries;

public abstract class FruitLeavesBlock
extends LeavesBlock
implements BonemealableBlock {
    public static final IntegerProperty AGE_2 = BlockStateProperties.AGE_2;
    public static final EnumProperty<CanFruitProperty> CAN_FRUIT = EnumProperty.create((String)"can_fruit", CanFruitProperty.class);
    public static final BooleanProperty RARE = BooleanProperty.create((String)"rare");

    protected abstract ItemStack getDropFruit();

    protected abstract int getTickDropMin();

    protected abstract int getTickDropMax();

    protected abstract int getClickDropMin();

    protected abstract int getClickDropMax();

    protected ItemStack getRareDropFruit() {
        return this.getDropFruit();
    }

    public FruitLeavesBlock(MapColor mapColor, SoundType soundType) {
        super(BlockBehaviour.Properties.of().mapColor(mapColor).sound(soundType).strength(0.2f).lightLevel(s -> 0).noOcclusion().randomTicks().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false).ignitedByLava().isSuffocating((bs, br, bp) -> false).isViewBlocking((bs, br, bp) -> false));
        this.registerDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)AGE_2, Integer.valueOf(0))).setValue(CAN_FRUIT, CanFruitProperty.UNINITIALIZED)).setValue((Property)RARE, Boolean.valueOf(false))).setValue((Property)PERSISTENT, Boolean.valueOf(false))).setValue((Property)DISTANCE, Integer.valueOf(7))).setValue((Property)WATERLOGGED, Boolean.valueOf(false)));
    }

    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(new Property[]{AGE_2, CAN_FRUIT, RARE});
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return (BlockState)((BlockState)((BlockState)super.getStateForPlacement(context).setValue((Property)AGE_2, Integer.valueOf(0))).setValue(CAN_FRUIT, CanFruitProperty.UNINITIALIZED)).setValue((Property)RARE, Boolean.valueOf(false));
    }

    public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
        return 30;
    }

    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    private ItemStack getDropForState(BlockState blockstate) {
        return (Boolean)blockstate.getValue((Property)RARE) != false ? this.getRareDropFruit() : this.getDropFruit();
    }

    private void initCanFruit(LevelAccessor world, BlockPos pos) {
        double chance = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).fruit_tree_leaves_fruit_chance;
        CanFruitProperty value = Math.random() < chance ? CanFruitProperty.TRUE : CanFruitProperty.FALSE;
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
        boolean exposed = false;
        for (Direction dir : Direction.values()) {
            BlockPos adjPos = pos.relative(dir);
            if (world.getBlockState(adjPos).isFaceSturdy((BlockGetter)world, adjPos, dir.getOpposite())) continue;
            exposed = true;
            break;
        }
        if (!exposed) {
            return;
        }
        if (blockstate.getValue(CAN_FRUIT) == CanFruitProperty.UNINITIALIZED) {
            this.initCanFruit((LevelAccessor)world, pos);
            return;
        }
        if (blockstate.getValue(CAN_FRUIT) != CanFruitProperty.TRUE) {
            return;
        }
        int age = (Integer)blockstate.getValue((Property)AGE_2);
        ManorsBountyModVariables.MapVariables vars = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world);
        if (age == 0) {
            if (Math.random() < vars.fruit_tree_blossom) {
                this.performGrow((LevelAccessor)world, pos, blockstate);
            }
        } else if (age == 1) {
            if (Math.random() < vars.fruit_tree_fruit) {
                this.performGrow((LevelAccessor)world, pos, blockstate);
            }
        } else if (age == 2) {
            if (vars.fruit_tree_drop > 0.0) {
                if (Math.random() < vars.fruit_tree_drop) {
                    world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_2, Integer.valueOf(0)), 3);
                    ItemStack drop = this.getDropForState(blockstate).copy();
                    drop.setCount(Mth.nextInt((RandomSource)RandomSource.create(), (int)this.getTickDropMin(), (int)this.getTickDropMax()));
                    double dropY = pos.getY();
                    for (int i = 1; i <= 16; ++i) {
                        BlockState belowState = world.getBlockState(pos.below(i));
                        if (belowState.isAir()) {
                            dropY = pos.getY() - i;
                            break;
                        }
                        if (!(belowState.getBlock() instanceof LeavesBlock)) break;
                    }
                    ItemEntity entityToSpawn = new ItemEntity((Level)world, (double)pos.getX() + 0.5, dropY, (double)pos.getZ() + 0.5, drop);
                    entityToSpawn.setPickUpDelay(10);
                    world.addFreshEntity(entityToSpawn);
                    world.playSound(null, pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.sweet_berry_bush.pick_berries")), SoundSource.BLOCKS, 1.0f, 1.0f);
                }
            } else if (vars.fruit_tree_drop < 0.0) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_2, Integer.valueOf(0)), 3);
            }
        }
    }

    public InteractionResult use(BlockState blockstate, Level world, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
        if ((Integer)blockstate.getValue((Property)AGE_2) == 2) {
            if (!world.isClientSide()) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_2, Integer.valueOf(0)), 3);
                ItemStack drop = this.getDropForState(blockstate).copy();
                drop.setCount(Mth.nextInt((RandomSource)RandomSource.create(), (int)this.getClickDropMin(), (int)this.getClickDropMax()));
                ItemHandlerHelper.giveItemToPlayer((Player)entity, (ItemStack)drop);
                world.playSound(null, pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.sweet_berry_bush.pick_berries")), SoundSource.BLOCKS, 1.0f, 1.0f);
                world.playSound(null, pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.item.pickup")), SoundSource.PLAYERS, 1.0f, 1.0f);
            }
            return InteractionResult.sidedSuccess((boolean)world.isClientSide());
        }
        return InteractionResult.PASS;
    }

    public boolean isValidBonemealTarget(LevelReader worldIn, BlockPos pos, BlockState blockstate, boolean clientSide) {
        return (Integer)blockstate.getValue((Property)AGE_2) != 2;
    }

    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState blockstate) {
        return true;
    }

    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState blockstate) {
        this.performGrow((LevelAccessor)world, pos, blockstate);
    }

    private void performGrow(LevelAccessor world, BlockPos pos, BlockState blockstate) {
        if (blockstate.getValue(CAN_FRUIT) == CanFruitProperty.UNINITIALIZED) {
            this.initCanFruit(world, pos);
            return;
        }
        if (!((Boolean)blockstate.getValue((Property)PERSISTENT)).booleanValue()) {
            if (blockstate.getValue(CAN_FRUIT) != CanFruitProperty.TRUE) {
                return;
            }
            int age = (Integer)blockstate.getValue((Property)AGE_2);
            if (age == 0) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_2, Integer.valueOf(1)), 3);
            } else if (age == 1) {
                if (blockstate.is(BlockTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_fruit_leaves"))) && Math.random() < ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_variant_chance) {
                    world.setBlock(pos, (BlockState)world.getBlockState(pos).setValue((Property)RARE, Boolean.valueOf(true)), 3);
                }
                world.setBlock(pos, (BlockState)world.getBlockState(pos).setValue((Property)AGE_2, Integer.valueOf(2)), 3);
            }
        } else {
            int age = (Integer)blockstate.getValue((Property)AGE_2);
            if (age == 0) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_2, Integer.valueOf(1)), 3);
            } else if (age == 1) {
                world.setBlock(pos, (BlockState)blockstate.setValue((Property)AGE_2, Integer.valueOf(0)), 3);
            }
        }
    }

    public static enum CanFruitProperty implements StringRepresentable
    {
        UNINITIALIZED("uninitialized"),
        TRUE("true"),
        FALSE("false");

        private final String name;

        private CanFruitProperty(String name) {
            this.name = name;
        }

        public String getSerializedName() {
            return this.name;
        }
    }
}

