package com.besson.manors_bounty.procedures;

import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.registries.ForgeRegistries;

public class PlateItemDisplayProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        double stack_1_x = 0.0;
        double stack_1_z = 0.0;
        double stack_2_x1 = 0.0;
        double stack_2_z1 = 0.0;
        double stack_2_x2 = 0.0;
        double stack_2_z2 = 0.0;
        double stack_3_x1 = 0.0;
        double stack_3_z1 = 0.0;
        double stack_3_x2 = 0.0;
        double stack_3_z2 = 0.0;
        double stack_3_x3 = 0.0;
        double stack_3_z3 = 0.0;
        double stack_4_x1 = 0.0;
        double stack_4_z1 = 0.0;
        double stack_4_x2 = 0.0;
        double stack_4_z2 = 0.0;
        double stack_4_x3 = 0.0;
        double stack_4_z3 = 0.0;
        double stack_4_x4 = 0.0;
        double stack_4_z4 = 0.0;
        String stack_1_left_rotation_1 = "";
        String stack_2_left_rotation_1 = "";
        String stack_2_left_rotation_2 = "";
        String stack_3_left_rotation_1 = "";
        if (PlateItemDisplayProcedure.getDirectionFromBlockState(blockstate) == Direction.NORTH) {
            stack_1_left_rotation_1 = "0.7071f,0f,0f,0.7071f";
            stack_2_left_rotation_1 = "0.6935f,0.1379f,-0.1379f,0.6935f";
            stack_2_left_rotation_2 = "0.6935f,-0.1379f,0.1379f,0.6935f";
            stack_3_left_rotation_1 = "0.6533f,-0.2706f,0.2706f,0.6533f";
            stack_1_x = 0.5;
            stack_1_z = 0.375;
            stack_2_x1 = 0.7;
            stack_2_z1 = 0.375;
            stack_2_x2 = 0.3;
            stack_2_z2 = 0.375;
            stack_3_x1 = 0.55;
            stack_3_z1 = 0.675;
            stack_3_x2 = 0.7;
            stack_3_z2 = 0.225;
            stack_3_x3 = 0.3;
            stack_3_z3 = 0.225;
            stack_4_x1 = 0.55;
            stack_4_z1 = 0.675;
            stack_4_x2 = 0.7;
            stack_4_z2 = 0.225;
            stack_4_x3 = 0.3;
            stack_4_z3 = 0.225;
            stack_4_x4 = 0.5;
            stack_4_z4 = 0.4;
        } else if (PlateItemDisplayProcedure.getDirectionFromBlockState(blockstate) == Direction.SOUTH) {
            stack_1_left_rotation_1 = "0f,0.7071f,-0.7071f,0f";
            stack_2_left_rotation_1 = "-0.1379f,0.6935f,-0.6935f,-0.1379f";
            stack_2_left_rotation_2 = "0.1379f,0.6935f,-0.6935f,0.1379f";
            stack_3_left_rotation_1 = "0.2706f, 0.6533f, -0.6533f, 0.2706f";
            stack_1_x = 0.5;
            stack_1_z = 0.625;
            stack_2_x1 = 0.3;
            stack_2_z1 = 0.625;
            stack_2_x2 = 0.7;
            stack_2_z2 = 0.625;
            stack_3_x1 = 0.45;
            stack_3_z1 = 0.325;
            stack_3_x2 = 0.3;
            stack_3_z2 = 0.775;
            stack_3_x3 = 0.7;
            stack_3_z3 = 0.775;
            stack_4_x1 = 0.45;
            stack_4_z1 = 0.325;
            stack_4_x2 = 0.3;
            stack_4_z2 = 0.775;
            stack_4_x3 = 0.7;
            stack_4_z3 = 0.775;
            stack_4_x4 = 0.5;
            stack_4_z4 = 0.6;
        } else if (PlateItemDisplayProcedure.getDirectionFromBlockState(blockstate) == Direction.WEST) {
            stack_1_left_rotation_1 = "0.5,0.5,-0.5,0.5";
            stack_2_left_rotation_1 = "0.392,0.588,-0.588,0.392";
            stack_2_left_rotation_2 = "0.588,0.392,-0.392,0.588";
            stack_3_left_rotation_1 = "0.6533, 0.2706, -0.2706, 0.6533";
            stack_1_x = 0.375;
            stack_1_z = 0.5;
            stack_2_x1 = 0.375;
            stack_2_z1 = 0.3;
            stack_2_x2 = 0.375;
            stack_2_z2 = 0.7;
            stack_3_x1 = 0.675;
            stack_3_z1 = 0.45;
            stack_3_x2 = 0.225;
            stack_3_z2 = 0.3;
            stack_3_x3 = 0.225;
            stack_3_z3 = 0.7;
            stack_4_x1 = 0.675;
            stack_4_z1 = 0.45;
            stack_4_x2 = 0.225;
            stack_4_z2 = 0.3;
            stack_4_x3 = 0.225;
            stack_4_z3 = 0.7;
            stack_4_x4 = 0.4;
            stack_4_z4 = 0.5;
        } else {
            stack_1_left_rotation_1 = "0.5,-0.5,0.5,0.5";
            stack_2_left_rotation_1 = "0.588,-0.392,0.392,0.588";
            stack_2_left_rotation_2 = "0.392,-0.588,0.588,0.392";
            stack_3_left_rotation_1 = "0.271, -0.654, 0.654, 0.271";
            stack_1_x = 0.625;
            stack_1_z = 0.5;
            stack_2_x1 = 0.625;
            stack_2_z1 = 0.7;
            stack_2_x2 = 0.625;
            stack_2_z2 = 0.3;
            stack_3_x1 = 0.325;
            stack_3_z1 = 0.55;
            stack_3_x2 = 0.775;
            stack_3_z2 = 0.7;
            stack_3_x3 = 0.775;
            stack_3_z3 = 0.3;
            stack_4_x1 = 0.325;
            stack_4_z1 = 0.55;
            stack_4_x2 = 0.775;
            stack_4_z2 = 0.7;
            stack_4_x3 = 0.775;
            stack_4_z3 = 0.3;
            stack_4_x4 = 0.6;
            stack_4_z4 = 0.5;
        }
        if (PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem() == ItemStack.EMPTY.getItem() && PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() == ItemStack.EMPTY.getItem() && PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().getItem() == ItemStack.EMPTY.getItem()) {
            if (world instanceof ServerLevel) {
                ServerLevel _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_1_x, y + 0.25, z + stack_1_z), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_1_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[0.9f,0.9f,1.5f]},item:{id:\"" + ForgeRegistries.ITEMS.getKey(PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem()).toString() + "\",Count:1b},plate_display:1b}");
            }
        } else if (PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() == ItemStack.EMPTY.getItem() && PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().getItem() == ItemStack.EMPTY.getItem()) {
            ServerLevel _level;
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_2_x1, y + 0.251, z + stack_2_z1), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_2_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[0.9f,0.9f,1.5f]},item:{id:\"" + ForgeRegistries.ITEMS.getKey(PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem()).toString() + "\",Count:1b},plate_display:1b}");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_2_x2, y + 0.25, z + stack_2_z2), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_2_left_rotation_2 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[0.9f,0.9f,1.5f]},item:{id:\"" + ForgeRegistries.ITEMS.getKey(PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem()).toString() + "\",Count:1b},plate_display:1b}");
            }
        } else if (PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().getItem() == ItemStack.EMPTY.getItem()) {
            ServerLevel _level;
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_3_x1, y + 0.252, z + stack_3_z1), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_3_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[0.9f,0.9f,1.5f]},item:{id:\"" + ForgeRegistries.ITEMS.getKey(PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem()).toString() + "\",Count:1b},plate_display:1b}");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_3_x2, y + 0.251, z + stack_3_z2), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_2_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[0.9f,0.9f,1.5f]},item:{id:\"" + ForgeRegistries.ITEMS.getKey(PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem()).toString() + "\",Count:1b},plate_display:1b}");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_3_x3, y + 0.25, z + stack_3_z3), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_2_left_rotation_2 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[0.9f,0.9f,1.5f]},item:{id:\"" + ForgeRegistries.ITEMS.getKey(PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem()).toString() + "\",Count:1b},plate_display:1b}");
            }
        } else {
            ServerLevel _level;
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_4_x1, y + 0.252, z + stack_4_z1), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_3_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[0.9f,0.9f,1.5f]},item:{id:\"" + ForgeRegistries.ITEMS.getKey(PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem()).toString() + "\",Count:1b},plate_display:1b}");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_4_x2, y + 0.251, z + stack_4_z2), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_2_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[0.9f,0.9f,1.5f]},item:{id:\"" + ForgeRegistries.ITEMS.getKey(PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem()).toString() + "\",Count:1b},plate_display:1b}");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_4_x3, y + 0.25, z + stack_4_z3), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_2_left_rotation_2 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[0.9f,0.9f,1.5f]},item:{id:\"" + ForgeRegistries.ITEMS.getKey(PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem()).toString() + "\",Count:1b},plate_display:1b}");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_4_x4, y + 0.295, z + stack_4_z4), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_1_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[0.9f,0.9f,1.5f]},item:{id:\"" + ForgeRegistries.ITEMS.getKey(PlateItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 3).copy().getItem()).toString() + "\",Count:1b},plate_display:1b}");
            }
        }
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

    private static ItemStack itemFromBlockInventory(LevelAccessor level, BlockPos pos, int slot) {
        AtomicReference<ItemStack> result = new AtomicReference<ItemStack>(ItemStack.EMPTY);
        BlockEntity entity = level.getBlockEntity(pos);
        if (entity != null) {
            entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> result.set(capability.getStackInSlot(slot)));
        }
        return result.get();
    }
}

