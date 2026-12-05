package com.besson.manors_bounty.procedures;

import java.util.concurrent.atomic.AtomicReference;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.BlocksPart5;

public class EggIncubatorItemDisplayProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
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
        String stack_1_left_rotation_1 = "";
        String stack_2_left_rotation_1 = "";
        String stack_3_left_rotation_1 = "";
        Object stack_2_egg = "";
        Object stack_3_egg = "";
        Object stack_1_egg = "";
        stack_1_left_rotation_1 = "-0.0784f, -0.1033f, 0.1005f, 0.9864f";
        stack_2_left_rotation_1 = "0.0285f, -0.1618f, -0.1293f, 0.9779f";
        stack_3_left_rotation_1 = "0.1048f, -0.0884f, 0.1624f, 0.9772f";
        stack_1_x = 0.5165;
        stack_1_z = 0.4845;
        stack_2_x1 = 0.375;
        stack_2_z1 = 0.375;
        stack_2_x2 = 0.6686;
        stack_2_z2 = 0.625;
        stack_3_x1 = 0.498;
        stack_3_z1 = 0.3125;
        stack_3_x2 = 0.6875;
        stack_3_z2 = 0.5829;
        stack_3_x3 = 0.375;
        stack_3_z3 = 0.6445;
        stack_1_egg = EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:block_eggs"))) ? ForgeRegistries.ITEMS.getKey(EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem()).toString() + "_block" : (EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:minecraft_block_eggs"))) ? (ForgeRegistries.ITEMS.getKey(EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem()).toString() + "_block").replace("minecraft:", "manors_bounty:") : ForgeRegistries.ITEMS.getKey(((Block)BlocksPart5.EGG_BLOCK.get()).asItem()).toString());
        stack_2_egg = EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:block_eggs"))) ? ForgeRegistries.ITEMS.getKey(EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem()).toString() + "_block" : (EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:minecraft_block_eggs"))) ? (ForgeRegistries.ITEMS.getKey(EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem()).toString() + "_block").replace("minecraft:", "manors_bounty:") : ForgeRegistries.ITEMS.getKey(((Block)BlocksPart5.EGG_BLOCK.get()).asItem()).toString());
        stack_3_egg = EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:block_eggs"))) ? ForgeRegistries.ITEMS.getKey(EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem()).toString() + "_block" : (EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:minecraft_block_eggs"))) ? (ForgeRegistries.ITEMS.getKey(EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem()).toString() + "_block").replace("minecraft:", "manors_bounty:") : ForgeRegistries.ITEMS.getKey(((Block)BlocksPart5.EGG_BLOCK.get()).asItem()).toString());
        if (EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 0).copy().getItem() != ItemStack.EMPTY.getItem()) {
            if (EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 1).copy().getItem() == ItemStack.EMPTY.getItem() && EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() == ItemStack.EMPTY.getItem()) {
                if (world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_1_x, y + 1.0, z + stack_1_z), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_1_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[1.8f,1.8f,1.8f]},item:{id:\"" + (String)stack_1_egg + "\",Count:1b},plate_display:1b}");
                }
            } else if (EggIncubatorItemDisplayProcedure.itemFromBlockInventory(world, BlockPos.containing((double)x, (double)y, (double)z), 2).copy().getItem() == ItemStack.EMPTY.getItem()) {
                ServerLevel _level;
                if (world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_2_x1, y + 1.0, z + stack_2_z1), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_1_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[1.8f,1.8f,1.8f]},item:{id:\"" + (String)stack_1_egg + "\",Count:1b},plate_display:1b}");
                }
                if (world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_2_x2, y + 1.0, z + stack_2_z2), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_2_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[1.8f,1.8f,1.8f]},item:{id:\"" + (String)stack_2_egg + "\",Count:1b},plate_display:1b}");
                }
            } else {
                ServerLevel _level;
                if (world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_3_x1, y + 1.0, z + stack_3_z1), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_1_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[1.8f,1.8f,1.8f]},item:{id:\"" + (String)stack_1_egg + "\",Count:1b},plate_display:1b}");
                }
                if (world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_3_x2, y + 1.0, z + stack_3_z2), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_2_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[1.8f,1.8f,1.8f]},item:{id:\"" + (String)stack_2_egg + "\",Count:1b},plate_display:1b}");
                }
                if (world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x + stack_3_x3, y + 1.0, z + stack_3_z3), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "/summon item_display ~ ~ ~ {item_display:\"ground\",transformation:{left_rotation:[" + stack_3_left_rotation_1 + "],right_rotation:[0f,0f,0f,1f],translation:[0f,-0.1f,0f],scale:[1.8f,1.8f,1.8f]},item:{id:\"" + (String)stack_3_egg + "\",Count:1b},plate_display:1b}");
                }
            }
        }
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

