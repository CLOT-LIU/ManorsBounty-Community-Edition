package com.besson.manors_bounty.block;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class ItemPottedBlock
extends FlowerPotBlock {
    private static final List<Mapping> MAPPINGS = new ArrayList<Mapping>();
    private final Supplier<? extends Item> itemSupplier;

    public ItemPottedBlock(Supplier<? extends Block> content, Supplier<? extends Item> item) {
        super(() -> (FlowerPotBlock)Blocks.FLOWER_POT, content, BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false));
        this.itemSupplier = item;
    }

    public void registerMapping(Supplier<? extends Block> pottedBlock) {
        MAPPINGS.add(new Mapping(this.itemSupplier, pottedBlock));
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    @SubscribeEvent
    public static void onRightClickPot(PlayerInteractEvent.RightClickBlock event) {
        BlockPos pos;
        Level level = event.getLevel();
        BlockState state = level.getBlockState(pos = event.getPos());
        if (!(state.getBlock() instanceof FlowerPotBlock) || !state.is(Blocks.FLOWER_POT)) {
            return;
        }
        Item heldItem = event.getItemStack().getItem();
        for (Mapping mapping : MAPPINGS) {
            if (heldItem != mapping.item.get()) continue;
            Player player = event.getEntity();
            ItemStack stack = event.getItemStack();
            level.setBlock(pos, mapping.pottedBlock.get().defaultBlockState(), 3);
            player.awardStat(Stats.POT_FLOWER);
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            level.gameEvent((Entity)player, GameEvent.BLOCK_CHANGE, pos);
            event.setCancellationResult(InteractionResult.sidedSuccess((boolean)level.isClientSide));
            event.setCanceled(true);
            return;
        }
    }

    private record Mapping(Supplier<? extends Item> item, Supplier<? extends Block> pottedBlock) {
    }
}

