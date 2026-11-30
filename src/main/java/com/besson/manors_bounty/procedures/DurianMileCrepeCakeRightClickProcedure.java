package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;

public class DurianMileCrepeCakeRightClickProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
        block20: {
            block19: {
                int n;
                block18: {
                    if (entity == null) {
                        return InteractionResult.PASS;
                    }
                    if (!(entity instanceof Player)) break block18;
                    Player _plr = (Player)entity;
                    if (_plr.getAbilities().instabuild) break block19;
                }
                if (entity instanceof Player) {
                    Player _plr = (Player)entity;
                    n = _plr.getFoodData().getFoodLevel();
                } else {
                    n = 0;
                }
                if (n >= 20) break block20;
            }
            if (!entity.isShiftKeyDown()) {
                int n;
                Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                if (property instanceof IntegerProperty) {
                    IntegerProperty _getip4 = (IntegerProperty)property;
                    n = (Integer)blockstate.getValue((Property)_getip4);
                } else {
                    n = -1;
                }
                if (n < 3) {
                    IntegerProperty _integerProp;
                    int n2;
                    Property property2 = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property2 instanceof IntegerProperty) {
                        IntegerProperty _getip6 = (IntegerProperty)property2;
                        n2 = (Integer)blockstate.getValue((Property)_getip6);
                    } else {
                        n2 = -1;
                    }
                    int _value = n2 + 1;
                    BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    BlockState _bs = world.getBlockState(_pos);
                    Property property3 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property3 instanceof IntegerProperty && (_integerProp = (IntegerProperty)property3).getPossibleValues().contains(_value)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                    }
                } else {
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), Blocks.AIR.defaultBlockState(), 3);
                }
                if (world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.generic.eat")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                    } else {
                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.generic.eat")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                    }
                }
                if (entity instanceof Player) {
                    Player player = (Player)entity;
                    player.getFoodData().eat(2, 0.3f);
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }
}

