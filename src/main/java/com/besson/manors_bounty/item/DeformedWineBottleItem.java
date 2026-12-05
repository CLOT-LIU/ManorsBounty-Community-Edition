package com.besson.manors_bounty.item;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart4;

public class DeformedWineBottleItem
extends ItemNameBlockItem {
    public DeformedWineBottleItem() {
        super((Block)BlocksPart4.DEFORMED_WINE_BOTTLE_BLOCK.get(), new Item.Properties());
    }

    public InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown()) {
            return super.useOn(context);
        }
        return InteractionResult.PASS;
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        BlockPos pos;
        BlockHitResult hitResult = DeformedWineBottleItem.getPlayerPOVHitResult((Level)level, (Player)player, (ClipContext.Fluid)ClipContext.Fluid.SOURCE_ONLY);
        if (hitResult.getType() == HitResult.Type.BLOCK && level.getFluidState(pos = hitResult.getBlockPos()).is(FluidTags.WATER)) {
            level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.BOTTLE_FILL, SoundSource.NEUTRAL, 1.0f, 1.0f);
            ItemStack heldStack = player.getItemInHand(hand);
            ItemStack filledStack = new ItemStack((ItemLike)ItemsPlain.BOTTLED_WATER.get());
            if (player.getAbilities().instabuild) {
                player.getInventory().add(filledStack);
                return InteractionResultHolder.sidedSuccess(heldStack, (boolean)level.isClientSide());
            }
            return InteractionResultHolder.sidedSuccess(ItemUtils.createFilledResult((ItemStack)heldStack, (Player)player, (ItemStack)filledStack), (boolean)level.isClientSide());
        }
        return InteractionResultHolder.pass(player.getItemInHand(hand));
    }
}

