package com.besson.manors_bounty.procedures;

import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class TagBlockOrSelfPlantProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, BlockState plant_blockstate, Direction direction, Entity entity, ItemStack itemstack, String tag_name) {
        block12: {
            block14: {
                block13: {
                    block9: {
                        block11: {
                            block10: {
                                if (direction == null || entity == null || tag_name == null) {
                                    return InteractionResult.PASS;
                                }
                                if (!new Object(){

                                    public boolean replaceable(LevelAccessor _world, BlockState _blockState) {
                                        Level _level = _world instanceof Level ? (Level)_world : null;
                                        BlockHitResult _pos = new BlockHitResult(Vec3.ZERO, Direction.DOWN, BlockPos.ZERO, false);
                                        boolean _flag = _blockState.canBeReplaced();
                                        boolean _flag2 = _level == null ? false : _blockState.canBeReplaced(new BlockPlaceContext(_level, null, InteractionHand.MAIN_HAND, ItemStack.EMPTY, _pos));
                                        boolean _flag3 = _level == null ? false : _blockState.canBeReplaced(new BlockPlaceContext(_level, null, InteractionHand.OFF_HAND, ItemStack.EMPTY, _pos));
                                        return _flag || _flag2 || _flag3;
                                    }
                                }.replaceable(world, world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z))) || !world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse(tag_name.toLowerCase(Locale.ENGLISH)))) && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock() != plant_blockstate.getBlock() || direction != Direction.UP) break block9;
                                world.setBlock(BlockPos.containing((double)x, (double)(y + 1.0), (double)z), plant_blockstate, 3);
                                if (world instanceof Level) {
                                    Level _level = (Level)world;
                                    _level.playSound(null, BlockPos.containing((double)x, (double)(y + 1.0), (double)z), plant_blockstate.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0f, 1.0f);
                                }
                                if (!(entity instanceof Player)) break block10;
                                Player _plr = (Player)entity;
                                if (_plr.getAbilities().instabuild) break block11;
                            }
                            itemstack.shrink(1);
                        }
                        return InteractionResult.SUCCESS;
                    }
                    if (!new Object(){

                        public boolean replaceable(LevelAccessor _world, BlockState _blockState) {
                            Level _level = _world instanceof Level ? (Level)_world : null;
                            BlockHitResult _pos = new BlockHitResult(Vec3.ZERO, Direction.DOWN, BlockPos.ZERO, false);
                            boolean _flag = _blockState.canBeReplaced();
                            boolean _flag2 = _level == null ? false : _blockState.canBeReplaced(new BlockPlaceContext(_level, null, InteractionHand.MAIN_HAND, ItemStack.EMPTY, _pos));
                            boolean _flag3 = _level == null ? false : _blockState.canBeReplaced(new BlockPlaceContext(_level, null, InteractionHand.OFF_HAND, ItemStack.EMPTY, _pos));
                            return _flag || _flag2 || _flag3;
                        }
                    }.replaceable(world, world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z))) || !world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse(tag_name.toLowerCase(Locale.ENGLISH))))) break block12;
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), plant_blockstate, 3);
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), plant_blockstate.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0f, 1.0f);
                    }
                    if (!(entity instanceof Player)) break block13;
                    Player _plr = (Player)entity;
                    if (_plr.getAbilities().instabuild) break block14;
                }
                itemstack.shrink(1);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}

