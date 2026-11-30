package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class ShiftDownPileVariableBlockPlaceProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState place_block, Direction direction, Entity entity, ItemStack itemstack, double state_max) {
        block29: {
            block36: {
                block35: {
                    IntegerProperty _integerProp;
                    int n;
                    int n2;
                    boolean hasFacing;
                    BlockState place_blockstate;
                    block32: {
                        block34: {
                            block33: {
                                IntegerProperty _integerProp2;
                                int n3;
                                int n4;
                                block28: {
                                    block31: {
                                        block30: {
                                            if (direction == null || entity == null) {
                                                return InteractionResult.PASS;
                                            }
                                            Direction playerFacing = entity instanceof Player ? entity.getDirection() : Direction.NORTH;
                                            place_blockstate = Blocks.AIR.defaultBlockState();
                                            place_blockstate = place_block;
                                            hasFacing = place_blockstate.getBlock().getStateDefinition().getProperty("facing") instanceof DirectionProperty;
                                            if (hasFacing) {
                                                DirectionProperty facingProp = (DirectionProperty)place_blockstate.getBlock().getStateDefinition().getProperty("facing");
                                                Direction rotatedDirection = playerFacing.getOpposite();
                                                place_blockstate = (BlockState)place_blockstate.setValue((Property)facingProp, rotatedDirection);
                                            }
                                            BlockPos clickedPos = BlockPos.containing((double)x, (double)y, (double)z);
                                            if (!entity.isShiftKeyDown() || direction == Direction.DOWN) break block28;
                                            BlockPos targetPos = clickedPos.relative(direction);
                                            BlockPos supportPos = targetPos.below();
                                            if (!world.getBlockState(supportPos).isFaceSturdy((BlockGetter)world, supportPos, Direction.UP) || !new Object(){

                                                public boolean replaceable(LevelAccessor _world, BlockState _blockState) {
                                                    Level _level = _world instanceof Level ? (Level)_world : null;
                                                    BlockHitResult _pos = new BlockHitResult(Vec3.ZERO, Direction.DOWN, BlockPos.ZERO, false);
                                                    boolean _flag = _blockState.canBeReplaced();
                                                    boolean _flag2 = _level == null ? false : _blockState.canBeReplaced(new BlockPlaceContext(_level, null, InteractionHand.MAIN_HAND, ItemStack.EMPTY, _pos));
                                                    boolean _flag3 = _level == null ? false : _blockState.canBeReplaced(new BlockPlaceContext(_level, null, InteractionHand.OFF_HAND, ItemStack.EMPTY, _pos));
                                                    return _flag || _flag2 || _flag3;
                                                }
                                            }.replaceable(world, world.getBlockState(targetPos))) break block29;
                                            world.setBlock(targetPos, place_blockstate, 3);
                                            if (world instanceof Level) {
                                                Level _level = (Level)world;
                                                _level.playSound(null, targetPos, place_blockstate.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0f, 1.0f);
                                            }
                                            if (!(entity instanceof Player)) break block30;
                                            Player _plr = (Player)entity;
                                            if (_plr.getAbilities().instabuild) break block31;
                                        }
                                        itemstack.shrink(1);
                                    }
                                    return InteractionResult.SUCCESS;
                                }
                                if (!world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)x, (double)y, (double)z), Direction.UP) || world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock() != place_blockstate.getBlock()) break block32;
                                Property targetPos = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                                if (targetPos instanceof IntegerProperty) {
                                    IntegerProperty _getip23 = (IntegerProperty)targetPos;
                                    n4 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip23);
                                } else {
                                    n4 = -1;
                                }
                                if (!((double)n4 < state_max) || direction != Direction.UP) break block32;
                                Property _plr = world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                                if (_plr instanceof IntegerProperty) {
                                    IntegerProperty _getip26 = (IntegerProperty)_plr;
                                    n3 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).getValue((Property)_getip26);
                                } else {
                                    n3 = -1;
                                }
                                int _value = n3 + 1;
                                BlockPos _pos = BlockPos.containing((double)x, (double)(y + 1.0), (double)z);
                                BlockState _bs = world.getBlockState(_pos);
                                Property property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                                if (property instanceof IntegerProperty && (_integerProp2 = (IntegerProperty)property).getPossibleValues().contains(_value)) {
                                    if (hasFacing) {
                                        DirectionProperty facingProp = (DirectionProperty)_bs.getBlock().getStateDefinition().getProperty("facing");
                                        Direction currentFacing = (Direction)_bs.getValue((Property)facingProp);
                                        world.setBlock(_pos, (BlockState)((BlockState)_bs.setValue((Property)_integerProp2, Integer.valueOf(_value))).setValue((Property)facingProp, currentFacing), 3);
                                    } else {
                                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp2, Integer.valueOf(_value)), 3);
                                    }
                                }
                                if (world instanceof Level) {
                                    Level _level = (Level)world;
                                    _level.playSound(null, BlockPos.containing((double)x, (double)(y + 1.0), (double)z), place_blockstate.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0f, 1.0f);
                                }
                                if (!(entity instanceof Player)) break block33;
                                Player _plr2 = (Player)entity;
                                if (_plr2.getAbilities().instabuild) break block34;
                            }
                            itemstack.shrink(1);
                        }
                        return InteractionResult.SUCCESS;
                    }
                    if (!world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)x, (double)(y - 1.0), (double)z), Direction.UP) || world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock() != place_blockstate.getBlock()) break block29;
                    Property _plr2 = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                    if (_plr2 instanceof IntegerProperty) {
                        IntegerProperty _getip36 = (IntegerProperty)_plr2;
                        n2 = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip36);
                    } else {
                        n2 = -1;
                    }
                    if (!((double)n2 < state_max)) break block29;
                    Property _bsProp = world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock().getStateDefinition().getProperty("blockstate");
                    if (_bsProp instanceof IntegerProperty) {
                        IntegerProperty _getip38 = (IntegerProperty)_bsProp;
                        n = (Integer)world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getValue((Property)_getip38);
                    } else {
                        n = -1;
                    }
                    int _value = n + 1;
                    BlockPos _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    BlockState _bs = world.getBlockState(_pos);
                    Property facingProp = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                    if (facingProp instanceof IntegerProperty && (_integerProp = (IntegerProperty)facingProp).getPossibleValues().contains(_value)) {
                        if (hasFacing) {
                            facingProp = (DirectionProperty)_bs.getBlock().getStateDefinition().getProperty("facing");
                            Direction currentFacing = (Direction)_bs.getValue(facingProp);
                            world.setBlock(_pos, (BlockState)((BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value))).setValue(facingProp, currentFacing), 3);
                        } else {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                        }
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), place_blockstate.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0f, 1.0f);
                    }
                    if (!(entity instanceof Player)) break block35;
                    Player _plr22 = (Player)entity;
                    if (_plr22.getAbilities().instabuild) break block36;
                }
                itemstack.shrink(1);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}

