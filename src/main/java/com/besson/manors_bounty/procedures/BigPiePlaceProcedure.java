package com.besson.manors_bounty.procedures;

import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;

public class BigPiePlaceProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
        if (entity == null) {
            return;
        }
        boolean place = false;
        ItemStack PieSlice = ItemStack.EMPTY;
        BlockPos _pos;
        Direction _dir;
        BlockState _bs;
        DirectionProperty _dp;
        IntegerProperty _integerProp;
        EnumProperty _ap;
        int _value;
        if (entity.isShiftKeyDown()) {
            Level _level;
            PieSlice = new ItemStack((ItemLike)ForgeRegistries.ITEMS.getValue(ResourceLocation.parse((ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString() + "_slice").toLowerCase(Locale.ENGLISH)))).copy();
            PieSlice.setCount(3);
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, PieSlice);
                entityToSpawn.setPickUpDelay(5);
                _level.addFreshEntity(entityToSpawn);
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.isClientSide()) {
                    _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.wool.break")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                } else {
                    _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.wool.break")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                }
            }
        } else {
            if (entity.getLookAngle().x >= 0.0 && entity.getLookAngle().z >= 0.0) {
                if (world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)z)).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)z), Direction.UP) && world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0)), Direction.UP) && world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)(z + 1.0))).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)(z + 1.0)), Direction.UP) && world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).canBeReplaced() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).canBeReplaced() && world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)(z + 1.0))).canBeReplaced()) {
                    _value = 1;
                    _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    _bs = world.getBlockState(_pos);
                    Property property = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                    if (property instanceof IntegerProperty && (_integerProp = (IntegerProperty)property).getPossibleValues().contains(_value)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                    }
                    _dir = Direction.NORTH;
                    _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    _bs = world.getBlockState(_pos);
                    Property _property = _bs.getBlock().getStateDefinition().getProperty("facing");
                    if (_property instanceof DirectionProperty && (_dp = (DirectionProperty)_property).getPossibleValues().contains(_dir)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_dp, _dir), 3);
                    } else {
                        _property = _bs.getBlock().getStateDefinition().getProperty("axis");
                        if (_property instanceof EnumProperty && (_ap = (EnumProperty)_property).getPossibleValues().contains(_dir.getAxis())) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_ap, _dir.getAxis()), 3);
                        }
                    }
                    world.setBlock(BlockPos.containing((double)(x + 1.0), (double)y, (double)z), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                        /*
                         * Enabled aggressive block sorting
                         */
                        public BlockState with(BlockState _bs, String _property, int _newValue) {
                            BlockState blockState;
                            Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                            if (_prop instanceof IntegerProperty) {
                                IntegerProperty _ip = (IntegerProperty)_prop;
                                if (_prop.getPossibleValues().contains(_newValue)) {
                                    blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                    return blockState;
                                }
                            }
                            blockState = _bs;
                            return blockState;
                        }
                    }.with(blockstate, "blockstate", 2), Direction.NORTH), 3);
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)(z + 1.0)), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                        /*
                         * Enabled aggressive block sorting
                         */
                        public BlockState with(BlockState _bs, String _property, int _newValue) {
                            BlockState blockState;
                            Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                            if (_prop instanceof IntegerProperty) {
                                IntegerProperty _ip = (IntegerProperty)_prop;
                                if (_prop.getPossibleValues().contains(_newValue)) {
                                    blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                    return blockState;
                                }
                            }
                            blockState = _bs;
                            return blockState;
                        }
                    }.with(blockstate, "blockstate", 3), Direction.NORTH), 3);
                    world.setBlock(BlockPos.containing((double)(x + 1.0), (double)y, (double)(z + 1.0)), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                        /*
                         * Enabled aggressive block sorting
                         */
                        public BlockState with(BlockState _bs, String _property, int _newValue) {
                            BlockState blockState;
                            Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                            if (_prop instanceof IntegerProperty) {
                                IntegerProperty _ip = (IntegerProperty)_prop;
                                if (_prop.getPossibleValues().contains(_newValue)) {
                                    blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                    return blockState;
                                }
                            }
                            blockState = _bs;
                            return blockState;
                        }
                    }.with(blockstate, "blockstate", 4), Direction.NORTH), 3);
                    place = true;
                }
            } else if (entity.getLookAngle().x >= 0.0 && entity.getLookAngle().z < 0.0) {
                if (world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)z)).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)z), Direction.UP) && world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z - 1.0))).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)x, (double)(y - 1.0), (double)(z - 1.0)), Direction.UP) && world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)(z - 1.0))).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)(x + 1.0), (double)(y - 1.0), (double)(z - 1.0)), Direction.UP) && world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)z)).canBeReplaced() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).canBeReplaced() && world.getBlockState(BlockPos.containing((double)(x + 1.0), (double)y, (double)(z - 1.0))).canBeReplaced()) {
                    _value = 3;
                    _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    _bs = world.getBlockState(_pos);
                    Property _dp2 = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                    if (_dp2 instanceof IntegerProperty && (_integerProp = (IntegerProperty)_dp2).getPossibleValues().contains(_value)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                    }
                    _dir = Direction.NORTH;
                    _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    _bs = world.getBlockState(_pos);
                    Property _property = _bs.getBlock().getStateDefinition().getProperty("facing");
                    if (_property instanceof DirectionProperty && (_dp = (DirectionProperty)_property).getPossibleValues().contains(_dir)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue(_dp, _dir), 3);
                    } else {
                        _property = _bs.getBlock().getStateDefinition().getProperty("axis");
                        if (_property instanceof EnumProperty && (_ap = (EnumProperty)_property).getPossibleValues().contains(_dir.getAxis())) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_ap, _dir.getAxis()), 3);
                        }
                    }
                    world.setBlock(BlockPos.containing((double)(x + 1.0), (double)y, (double)z), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                        /*
                         * Enabled aggressive block sorting
                         */
                        public BlockState with(BlockState _bs, String _property, int _newValue) {
                            BlockState blockState;
                            Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                            if (_prop instanceof IntegerProperty) {
                                IntegerProperty _ip = (IntegerProperty)_prop;
                                if (_prop.getPossibleValues().contains(_newValue)) {
                                    blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                    return blockState;
                                }
                            }
                            blockState = _bs;
                            return blockState;
                        }
                    }.with(blockstate, "blockstate", 4), Direction.NORTH), 3);
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)(z - 1.0)), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                        /*
                         * Enabled aggressive block sorting
                         */
                        public BlockState with(BlockState _bs, String _property, int _newValue) {
                            BlockState blockState;
                            Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                            if (_prop instanceof IntegerProperty) {
                                IntegerProperty _ip = (IntegerProperty)_prop;
                                if (_prop.getPossibleValues().contains(_newValue)) {
                                    blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                    return blockState;
                                }
                            }
                            blockState = _bs;
                            return blockState;
                        }
                    }.with(blockstate, "blockstate", 1), Direction.NORTH), 3);
                    world.setBlock(BlockPos.containing((double)(x + 1.0), (double)y, (double)(z - 1.0)), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                        /*
                         * Enabled aggressive block sorting
                         */
                        public BlockState with(BlockState _bs, String _property, int _newValue) {
                            BlockState blockState;
                            Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                            if (_prop instanceof IntegerProperty) {
                                IntegerProperty _ip = (IntegerProperty)_prop;
                                if (_prop.getPossibleValues().contains(_newValue)) {
                                    blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                    return blockState;
                                }
                            }
                            blockState = _bs;
                            return blockState;
                        }
                    }.with(blockstate, "blockstate", 2), Direction.NORTH), 3);
                    place = true;
                }
            } else if (entity.getLookAngle().x < 0.0 && entity.getLookAngle().z < 0.0) {
                if (world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)z)).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)z), Direction.UP) && world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z - 1.0))).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)x, (double)(y - 1.0), (double)(z - 1.0)), Direction.UP) && world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)(z - 1.0))).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)(z - 1.0)), Direction.UP) && world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).canBeReplaced() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z - 1.0))).canBeReplaced() && world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)(z - 1.0))).canBeReplaced()) {
                    _value = 4;
                    _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    _bs = world.getBlockState(_pos);
                    Property _dpProp = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                    if (_dpProp instanceof IntegerProperty && (_integerProp = (IntegerProperty)_dpProp).getPossibleValues().contains(_value)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                    }
                    _dir = Direction.NORTH;
                    _pos = BlockPos.containing((double)x, (double)y, (double)z);
                    _bs = world.getBlockState(_pos);
                    Property _property = _bs.getBlock().getStateDefinition().getProperty("facing");
                    if (_property instanceof DirectionProperty && (_dp = (DirectionProperty)_property).getPossibleValues().contains(_dir)) {
                        world.setBlock(_pos, (BlockState)_bs.setValue(_dp, _dir), 3);
                    } else {
                        _property = _bs.getBlock().getStateDefinition().getProperty("axis");
                        if (_property instanceof EnumProperty && (_ap = (EnumProperty)_property).getPossibleValues().contains(_dir.getAxis())) {
                            world.setBlock(_pos, (BlockState)_bs.setValue((Property)_ap, _dir.getAxis()), 3);
                        }
                    }
                    world.setBlock(BlockPos.containing((double)(x - 1.0), (double)y, (double)z), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                        /*
                         * Enabled aggressive block sorting
                         */
                        public BlockState with(BlockState _bs, String _property, int _newValue) {
                            BlockState blockState;
                            Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                            if (_prop instanceof IntegerProperty) {
                                IntegerProperty _ip = (IntegerProperty)_prop;
                                if (_prop.getPossibleValues().contains(_newValue)) {
                                    blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                    return blockState;
                                }
                            }
                            blockState = _bs;
                            return blockState;
                        }
                    }.with(blockstate, "blockstate", 3), Direction.NORTH), 3);
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)(z - 1.0)), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                        /*
                         * Enabled aggressive block sorting
                         */
                        public BlockState with(BlockState _bs, String _property, int _newValue) {
                            BlockState blockState;
                            Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                            if (_prop instanceof IntegerProperty) {
                                IntegerProperty _ip = (IntegerProperty)_prop;
                                if (_prop.getPossibleValues().contains(_newValue)) {
                                    blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                    return blockState;
                                }
                            }
                            blockState = _bs;
                            return blockState;
                        }
                    }.with(blockstate, "blockstate", 2), Direction.NORTH), 3);
                    world.setBlock(BlockPos.containing((double)(x - 1.0), (double)y, (double)(z - 1.0)), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                        /*
                         * Enabled aggressive block sorting
                         */
                        public BlockState with(BlockState _bs, String _property, int _newValue) {
                            BlockState blockState;
                            Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                            if (_prop instanceof IntegerProperty) {
                                IntegerProperty _ip = (IntegerProperty)_prop;
                                if (_prop.getPossibleValues().contains(_newValue)) {
                                    blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                    return blockState;
                                }
                            }
                            blockState = _bs;
                            return blockState;
                        }
                    }.with(blockstate, "blockstate", 1), Direction.NORTH), 3);
                    place = true;
                }
            } else if (entity.getLookAngle().x < 0.0 && entity.getLookAngle().z >= 0.0 && world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)z)).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)z), Direction.UP) && world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0))).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)x, (double)(y - 1.0), (double)(z + 1.0)), Direction.UP) && world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)(z + 1.0))).isFaceSturdy((BlockGetter)world, BlockPos.containing((double)(x - 1.0), (double)(y - 1.0), (double)(z + 1.0)), Direction.UP) && world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)z)).canBeReplaced() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)(z + 1.0))).canBeReplaced() && world.getBlockState(BlockPos.containing((double)(x - 1.0), (double)y, (double)(z + 1.0))).canBeReplaced()) {
                _value = 2;
                _pos = BlockPos.containing((double)x, (double)y, (double)z);
                _bs = world.getBlockState(_pos);
                Property _dpProp = _bs.getBlock().getStateDefinition().getProperty("blockstate");
                if (_dpProp instanceof IntegerProperty && (_integerProp = (IntegerProperty)_dpProp).getPossibleValues().contains(_value)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue((Property)_integerProp, Integer.valueOf(_value)), 3);
                }
                _dir = Direction.NORTH;
                _pos = BlockPos.containing((double)x, (double)y, (double)z);
                _bs = world.getBlockState(_pos);
                Property _property = _bs.getBlock().getStateDefinition().getProperty("facing");
                if (_property instanceof DirectionProperty && (_dp = (DirectionProperty)_property).getPossibleValues().contains(_dir)) {
                    world.setBlock(_pos, (BlockState)_bs.setValue(_dp, _dir), 3);
                } else {
                    _property = _bs.getBlock().getStateDefinition().getProperty("axis");
                    if (_property instanceof EnumProperty && (_ap = (EnumProperty)_property).getPossibleValues().contains(_dir.getAxis())) {
                        world.setBlock(_pos, (BlockState)_bs.setValue((Property)_ap, _dir.getAxis()), 3);
                    }
                }
                world.setBlock(BlockPos.containing((double)(x - 1.0), (double)y, (double)z), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                    /*
                     * Enabled aggressive block sorting
                     */
                    public BlockState with(BlockState _bs, String _property, int _newValue) {
                        BlockState blockState;
                        Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                        if (_prop instanceof IntegerProperty) {
                            IntegerProperty _ip = (IntegerProperty)_prop;
                            if (_prop.getPossibleValues().contains(_newValue)) {
                                blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                return blockState;
                            }
                        }
                        blockState = _bs;
                        return blockState;
                    }
                }.with(blockstate, "blockstate", 1), Direction.NORTH), 3);
                world.setBlock(BlockPos.containing((double)x, (double)y, (double)(z + 1.0)), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                    /*
                     * Enabled aggressive block sorting
                     */
                    public BlockState with(BlockState _bs, String _property, int _newValue) {
                        BlockState blockState;
                        Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                        if (_prop instanceof IntegerProperty) {
                            IntegerProperty _ip = (IntegerProperty)_prop;
                            if (_prop.getPossibleValues().contains(_newValue)) {
                                blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                return blockState;
                            }
                        }
                        blockState = _bs;
                        return blockState;
                    }
                }.with(blockstate, "blockstate", 4), Direction.NORTH), 3);
                world.setBlock(BlockPos.containing((double)(x - 1.0), (double)y, (double)(z + 1.0)), BigPiePlaceProcedure.blockStateWithDirection(new Object(){

                    /*
                     * Enabled aggressive block sorting
                     */
                    public BlockState with(BlockState _bs, String _property, int _newValue) {
                        BlockState blockState;
                        Property _prop = _bs.getBlock().getStateDefinition().getProperty(_property);
                        if (_prop instanceof IntegerProperty) {
                            IntegerProperty _ip = (IntegerProperty)_prop;
                            if (_prop.getPossibleValues().contains(_newValue)) {
                                blockState = (BlockState)_bs.setValue((Property)_ip, Integer.valueOf(_newValue));
                                return blockState;
                            }
                        }
                        blockState = _bs;
                        return blockState;
                    }
                }.with(blockstate, "blockstate", 3), Direction.NORTH), 3);
                place = true;
            }
            if (!place) {
                Level _level;
                PieSlice = new ItemStack((ItemLike)ForgeRegistries.ITEMS.getValue(ResourceLocation.parse((ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString() + "_slice").toLowerCase(Locale.ENGLISH)))).copy();
                PieSlice.setCount(3);
                if (world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, PieSlice);
                    entityToSpawn.setPickUpDelay(5);
                    _level.addFreshEntity(entityToSpawn);
                }
                if (world instanceof Level) {
                    _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.wool.break")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                    } else {
                        _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.wool.break")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                    }
                }
            }
        }
    }

    private static BlockState blockStateWithDirection(BlockState blockState, Direction newValue) {
        EnumProperty ep;
        DirectionProperty dp;
        Property prop = blockState.getBlock().getStateDefinition().getProperty("facing");
        if (prop instanceof DirectionProperty && (dp = (DirectionProperty)prop).getPossibleValues().contains(newValue)) {
            return (BlockState)blockState.setValue((Property)dp, newValue);
        }
        prop = blockState.getBlock().getStateDefinition().getProperty("axis");
        return prop instanceof EnumProperty && (ep = (EnumProperty)prop).getPossibleValues().contains(newValue.getAxis()) ? (BlockState)blockState.setValue((Property)ep, newValue.getAxis()) : blockState;
    }
}

