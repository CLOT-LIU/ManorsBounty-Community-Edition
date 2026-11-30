package com.besson.manors_bounty.procedures;

import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;

public class CakeTongsTurnProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
        if (entity == null) {
            return InteractionResult.PASS;
        }
        if (new ItemStack((ItemLike)ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString().replace("_block", "").toLowerCase(Locale.ENGLISH)))).is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:cake_tongs_turnable"))) && !entity.isShiftKeyDown()) {
            DirectionProperty _dp;
            Direction _dir = CakeTongsTurnProcedure.getDirectionFromBlockState(blockstate).getClockWise(Direction.Axis.Y);
            BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
            BlockState _bs = world.getBlockState(_pos);
            Property _property = _bs.getBlock().getStateDefinition().getProperty("facing");
            if (_property instanceof DirectionProperty && (_dp = (DirectionProperty)_property).getPossibleValues().contains(_dir)) {
                world.setBlock(_pos, (BlockState)_bs.setValue((Property)_dp, _dir), 3);
            } else {
                EnumProperty _ap;
                _property = _bs.getBlock().getStateDefinition().getProperty("axis");
                if (_property instanceof EnumProperty && (_ap = (EnumProperty)_property).getPossibleValues().contains(_dir.getAxis())) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_ap, _dir.getAxis()), 3);
                }
            }
            if (world instanceof Level) {
                Level _level = (Level)world;
                if (!_level.isClientSide()) {
                    _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.wool.place")), SoundSource.BLOCKS, 1.0f, 1.0f);
                } else {
                    _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.wool.place")), SoundSource.BLOCKS, 1.0f, 1.0f, false);
                }
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    private static Direction getDirectionFromBlockState(BlockState blockState) {
        EnumProperty ep;
        Property prop = blockState.getBlock().getStateDefinition().getProperty("facing");
        if (prop instanceof DirectionProperty) {
            DirectionProperty dp = (DirectionProperty)prop;
            return (Direction)blockState.getValue((Property)dp);
        }
        prop = blockState.getBlock().getStateDefinition().getProperty("axis");
        return prop instanceof EnumProperty && (ep = (EnumProperty)prop).getPossibleValues().toArray()[0] instanceof Direction.Axis ? Direction.fromAxisAndDirection((Direction.Axis)((Direction.Axis)blockState.getValue((Property)ep)), (Direction.AxisDirection)Direction.AxisDirection.POSITIVE) : Direction.NORTH;
    }
}

