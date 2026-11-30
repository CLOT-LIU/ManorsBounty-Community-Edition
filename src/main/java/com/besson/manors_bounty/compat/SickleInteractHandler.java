package com.besson.manors_bounty.compat;

import com.besson.manors_bounty.BerryBushBlock;
import com.besson.manors_bounty.DoubleCropBlock;
import com.besson.manors_bounty.HangingFruitBlock;
import com.besson.manors_bounty.StackableCropBlock;
import com.besson.manors_bounty.procedures.Sickle3xRightClickProcedure;
import com.besson.manors_bounty.procedures.Sickle5xRightClickProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class SickleInteractHandler {
    private static final ResourceLocation SICKLES_TAG = ResourceLocation.fromNamespaceAndPath("manors_bounty", "tools/sickles");
    private static final ResourceLocation SICKLES_5X_TAG = ResourceLocation.fromNamespaceAndPath("manors_bounty", "tools/sickles_5x");

    private static InteractionResult checkHarvestable(BlockState state) {
        Property age;
        Block block = state.getBlock();
        if (state.is(BlockTags.create((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "not_harvestable")))) {
            return InteractionResult.PASS;
        }
        if (state.is(BlockTags.create((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "sickle_destroy")))) {
            return InteractionResult.SUCCESS;
        }
        if (block instanceof HangingFruitBlock || block instanceof StackableCropBlock) {
            return InteractionResult.SUCCESS;
        }
        if (block instanceof DoubleCropBlock) {
            DoubleCropBlock crop = (DoubleCropBlock)block;
            age = (IntegerProperty)block.getStateDefinition().getProperty("age");
            if (age != null && (Integer)state.getValue(age) >= crop.getMaxAge()) {
                return InteractionResult.SUCCESS;
            }
        }
        if (block instanceof BerryBushBlock) {
            BerryBushBlock bush = (BerryBushBlock)block;
            if ((Integer)state.getValue((Property)BerryBushBlock.AGE) >= bush.getMaxAge()) {
                return InteractionResult.SUCCESS;
            }
        }
        if ((age = block.getStateDefinition().getProperty("age")) instanceof IntegerProperty) {
            IntegerProperty age2 = (IntegerProperty)age;
            int maxAge = age2.getPossibleValues().stream().max(Integer::compareTo).orElse(0);
            if ((Integer)state.getValue((Property)age2) == maxAge) {
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack held = event.getItemStack();
        if (held.is(ItemTags.create((ResourceLocation)SICKLES_TAG))) {
            if (event.getEntity() == null) {
                return;
            }
            BlockPos pos = event.getPos();
            BlockState state = event.getLevel().getBlockState(pos);
            if (event.getLevel().isClientSide()) {
                InteractionResult clientResult = SickleInteractHandler.checkHarvestable(state);
                if (clientResult != InteractionResult.PASS) {
                    event.setCanceled(true);
                    event.setCancellationResult(InteractionResult.SUCCESS);
                }
                return;
            }
            InteractionResult result = held.is(ItemTags.create((ResourceLocation)SICKLES_5X_TAG)) ? Sickle5xRightClickProcedure.execute((LevelAccessor)event.getLevel(), pos.getX(), pos.getY(), pos.getZ(), state, event.getEntity()) : Sickle3xRightClickProcedure.execute((LevelAccessor)event.getLevel(), pos.getX(), pos.getY(), pos.getZ(), state, event.getEntity());
            if (result != InteractionResult.PASS) {
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.SUCCESS);
            }
        }
    }
}

