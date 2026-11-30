package com.besson.manors_bounty.block;

import com.besson.manors_bounty.BerryBushBlock;
import com.besson.manors_bounty.DoubleCropBlock;
import com.besson.manors_bounty.StackableCropBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.PlantType;
import net.minecraftforge.common.util.ForgeSoundType;
import net.minecraftforge.registries.ForgeRegistries;

public class RichBlackDirtFarmlandBlock
extends FarmBlock {
    public RichBlackDirtFarmlandBlock() {
        super(BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.TERRACOTTA_GRAY).sound((SoundType)new ForgeSoundType(1.0f, 1.0f, () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.break")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.step")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.place")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.hit")), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.rooted_dirt.fall")))).strength(1.6f, 0.6f).noOcclusion().randomTicks().isRedstoneConductor((bs, br, bp) -> false));
        this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)MOISTURE, Integer.valueOf(7)));
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 15;
    }

    public boolean canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction direction, IPlantable plantable) {
        PlantType plantType = plantable.getPlantType(world, pos.relative(direction));
        return plantType == PlantType.CROP || plantType == PlantType.PLAINS;
    }

    public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        BlockState above;
        if ((Integer)state.getValue((Property)MOISTURE) < 7) {
            world.setBlock(pos, (BlockState)state.setValue((Property)MOISTURE, Integer.valueOf(7)), 2);
        }
        if (((above = world.getBlockState(pos.above())).getBlock() instanceof CropBlock || above.getBlock() instanceof BushBlock || above.getBlock() instanceof BerryBushBlock || above.getBlock() instanceof DoubleCropBlock || above.getBlock() instanceof StackableCropBlock || above.getBlock() instanceof SaplingBlock) && random.nextFloat() < 0.25f) {
            BlockPos cropPos = pos.above();
            if (BoneMealItem.growCrop((ItemStack)new ItemStack((ItemLike)Items.BONE_MEAL), (Level)world, (BlockPos)cropPos)) {
                world.levelEvent(2005, cropPos, 0);
            }
            if (random.nextFloat() < 0.05f && BoneMealItem.growCrop((ItemStack)new ItemStack((ItemLike)Items.BONE_MEAL), (Level)world, (BlockPos)cropPos)) {
                world.levelEvent(2005, cropPos, 0);
            }
        }
    }

    public void fallOn(Level world, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
        entity.causeFallDamage(fallDistance, 1.0f, world.damageSources().fall());
    }

    public void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
    }
}

