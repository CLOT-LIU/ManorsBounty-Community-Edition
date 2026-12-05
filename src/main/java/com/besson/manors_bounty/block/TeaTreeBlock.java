package com.besson.manors_bounty.block;

import com.besson.manors_bounty.BerryBushBlock;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.besson.manors_bounty.init.ItemsFood;

public class TeaTreeBlock
extends BerryBushBlock {
    private static final VoxelShape[] SHAPES = new VoxelShape[]{Block.box((double)2.0, (double)0.0, (double)2.0, (double)14.0, (double)10.0, (double)14.0), Block.box((double)2.0, (double)0.0, (double)2.0, (double)14.0, (double)10.0, (double)14.0), Block.box((double)0.0, (double)1.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0), Block.box((double)0.0, (double)1.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0), Block.box((double)0.0, (double)1.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0)};

    public TeaTreeBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.AZALEA).strength(2.0f).noOcclusion().randomTicks().pushReaction(PushReaction.DESTROY).ignitedByLava());
    }

    @Override
    protected VoxelShape[] getShapes() {
        return SHAPES;
    }

    public VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return (Integer)state.getValue((Property)AGE) <= 1 ? Shapes.empty() : SHAPES[(Integer)state.getValue((Property)AGE)];
    }

    @Override
    public ItemStack getDropItem() {
        return new ItemStack((ItemLike)ItemsFood.TEA_LEAVES.get());
    }

    @Override
    protected double getDropYOffset() {
        return 1.0;
    }

    @Override
    public int getMaxAge() {
        return 4;
    }

    @Override
    public int getHarvestResetAge() {
        return 2;
    }

    @Override
    public int getDropMin() {
        return 3;
    }

    @Override
    public int getDropMax() {
        return 5;
    }

    @Override
    protected float getGrowthChance() {
        return 0.2f;
    }
}

