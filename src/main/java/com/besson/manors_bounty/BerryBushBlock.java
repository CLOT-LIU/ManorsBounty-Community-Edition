package com.besson.manors_bounty;

import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public abstract class BerryBushBlock
extends BushBlock
implements BonemealableBlock {
    public static final IntegerProperty AGE = IntegerProperty.create((String)"age", (int)0, (int)4);
    public static final BooleanProperty TRIMMED = BooleanProperty.create((String)"trimmed");
    public static final BooleanProperty RARE = BooleanProperty.create((String)"rare");

    protected abstract VoxelShape[] getShapes();

    public abstract ItemStack getDropItem();

    public abstract int getMaxAge();

    public abstract int getHarvestResetAge();

    public abstract int getDropMin();

    public abstract int getDropMax();

    protected abstract float getGrowthChance();

    protected ItemStack getSeedItem() {
        return this.getDropItem();
    }

    protected int getRareCheckAge() {
        return 3;
    }

    public ItemStack getRareDropItem() {
        return this.getDropItem();
    }

    protected double getDropYOffset() {
        return 0.0;
    }

    public BerryBushBlock() {
        this(BlockBehaviour.Properties.of().sound(SoundType.SWEET_BERRY_BUSH).instabreak().noCollission().speedFactor(0.3f).noOcclusion().randomTicks().pushReaction(PushReaction.DESTROY).ignitedByLava());
    }

    public BerryBushBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)AGE, Integer.valueOf(0))).setValue((Property)TRIMMED, Boolean.valueOf(false))).setValue((Property)RARE, Boolean.valueOf(false)));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{AGE, TRIMMED, RARE});
    }

    protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return state.is(BlockTags.create((ResourceLocation)ResourceLocation.fromNamespaceAndPath("minecraft", "dirt")));
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return this.getShapes()[Math.min((Integer)state.getValue((Property)AGE), this.getShapes().length - 1)];
    }

    private BlockState advanceAge(BlockState state, ServerLevel world) {
        int age = (Integer)state.getValue((Property)AGE);
        int newAge = Math.min(age + 1, this.getMaxAge());
        state = (BlockState)state.setValue((Property)AGE, Integer.valueOf(newAge));
        if (age == this.getRareCheckAge()) {
            boolean isRare = Math.random() <= ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_variant_chance;
            state = (BlockState)state.setValue((Property)RARE, Boolean.valueOf(isRare));
        }
        return state;
    }

    public boolean isRandomlyTicking(BlockState state) {
        return (Integer)state.getValue((Property)AGE) < this.getMaxAge() && (Boolean)state.getValue((Property)TRIMMED) == false;
    }

    public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (!world.isAreaLoaded(pos, 1)) {
            return;
        }
        if ((Integer)state.getValue((Property)AGE) < this.getMaxAge() && !((Boolean)state.getValue((Property)TRIMMED)).booleanValue() && random.nextFloat() < this.getGrowthChance()) {
            world.setBlock(pos, this.advanceAge(state, world), 2);
        }
    }

    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state, boolean isClient) {
        return (Integer)state.getValue((Property)AGE) < this.getMaxAge() && (Boolean)state.getValue((Property)TRIMMED) == false;
    }

    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        world.setBlock(pos, this.advanceAge(state, world), 2);
    }

    private ItemStack getDropForState(BlockState state) {
        return (Boolean)state.getValue((Property)RARE) != false ? this.getRareDropItem() : this.getDropItem();
    }

    public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        boolean holdingSickle;
        ItemStack held = player.getItemInHand(hand);
        int age = (Integer)state.getValue((Property)AGE);
        if (held.getItem() == Items.SHEARS && age < this.getMaxAge()) {
            if (!world.isClientSide) {
                world.setBlock(pos, (BlockState)state.setValue((Property)TRIMMED, Boolean.valueOf((Boolean)state.getValue((Property)TRIMMED) == false)), 2);
                world.playSound(null, pos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0f, 1.0f);
            }
            return InteractionResult.sidedSuccess((boolean)world.isClientSide);
        }
        if (age == this.getMaxAge() && !(holdingSickle = held.is(ItemTags.create((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "tools/sickles"))))) {
            if (!world.isClientSide) {
                ItemStack dropItem = this.getDropForState(state);
                world.setBlock(pos, (BlockState)((BlockState)((BlockState)state.setValue((Property)AGE, Integer.valueOf(this.getHarvestResetAge()))).setValue((Property)TRIMMED, Boolean.valueOf(false))).setValue((Property)RARE, Boolean.valueOf(false)), 2);
                int count = Mth.nextInt((RandomSource)world.random, (int)this.getDropMin(), (int)this.getDropMax());
                if (world instanceof ServerLevel) {
                    ServerLevel serverLevel = (ServerLevel)world;
                    ItemEntity drop = new ItemEntity((Level)serverLevel, (double)pos.getX() + 0.5, (double)pos.getY() + this.getDropYOffset(), (double)pos.getZ() + 0.5, new ItemStack((ItemLike)dropItem.getItem(), count));
                    drop.setPickUpDelay(10);
                    serverLevel.addFreshEntity((Entity)drop);
                }
                world.playSound(null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0f, 1.0f);
            }
            return InteractionResult.sidedSuccess((boolean)world.isClientSide);
        }
        return InteractionResult.PASS;
    }

    public ItemStack getCloneItemStack(BlockGetter world, BlockPos pos, BlockState state) {
        return this.getSeedItem();
    }
}

