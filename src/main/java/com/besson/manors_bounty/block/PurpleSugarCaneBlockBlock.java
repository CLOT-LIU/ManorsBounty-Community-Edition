package com.besson.manors_bounty.block;

import com.besson.manors_bounty.StackableCropBlock;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.ItemsPlain;

public class PurpleSugarCaneBlockBlock
extends StackableCropBlock {
    private static final VoxelShape BASE_SHAPE = Block.box((double)6.5, (double)0.0, (double)6.5, (double)9.5, (double)16.0, (double)9.5);

    public PurpleSugarCaneBlockBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.BAMBOO).strength(1.0f).noOcclusion().randomTicks().isRedstoneConductor((bs, br, bp) -> false).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ));
    }

    @Override
    protected IntegerProperty getAgeProperty() {
        return BlockStateProperties.AGE_7;
    }

    @Override
    protected ItemStack getSeedItem() {
        return new ItemStack((ItemLike)ItemsPlain.PURPLE_SUGAR_CANE.get());
    }

    @Override
    public int getMaxAge() {
        return 7;
    }

    @Override
    protected float getGrowthChance() {
        return 0.33f;
    }

    @Override
    protected VoxelShape getShapeForState(int age, boolean top) {
        return BASE_SHAPE;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        Vec3 offset = state.getOffset(world, pos);
        return BASE_SHAPE.move(offset.x, offset.y, offset.z);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return state.is(BlockTags.create((ResourceLocation)ResourceLocation.fromNamespaceAndPath("minecraft", "dirt")));
    }

    @Override
    protected void grow(ServerLevel world, BlockState state, BlockPos pos) {
        BlockPos abovePos = pos.above();
        if (!world.getBlockState(abovePos).canBeReplaced()) {
            return;
        }
        int currentAge = (Integer)state.getValue((Property)this.getAgeProperty());
        int newAge = Math.min(currentAge + 1, this.getMaxAge());
        if (newAge >= 5 && world.random.nextFloat() < 0.25f) {
            newAge = this.getMaxAge();
        }
        world.setBlock(pos, (BlockState)state.setValue((Property)TOP, Boolean.valueOf(false)), 2);
        world.setBlock(abovePos, (BlockState)((BlockState)this.defaultBlockState().setValue((Property)this.getAgeProperty(), Integer.valueOf(newAge))).setValue((Property)TOP, Boolean.valueOf(true)), 3);
    }
}

