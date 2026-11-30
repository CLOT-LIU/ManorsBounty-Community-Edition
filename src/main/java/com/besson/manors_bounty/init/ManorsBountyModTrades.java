package com.besson.manors_bounty.init;

import java.util.List;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.BasicItemListing;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.FORGE)
public class ManorsBountyModTrades {
    @SubscribeEvent
    public static void registerTrades(VillagerTradesEvent event) {
        if (event.getType() == VillagerProfession.FARMER) {
            ((List)event.getTrades().get(1)).add(new BasicItemListing(new ItemStack((ItemLike)Items.EMERALD, 6), new ItemStack((ItemLike)ManorsBountyModItems.ORANGE.get(), 4), new ItemStack((ItemLike)ManorsBountyModBlocks.LEMON_SEED.get(), 2), 10, 5, 0.05f));
        }
        if (event.getType() == VillagerProfession.CLERIC) {
            ((List)event.getTrades().get(1)).add(new BasicItemListing(new ItemStack((ItemLike)Items.EMERALD, 2), new ItemStack((ItemLike)ManorsBountyModItems.PEARL_ROCK.get()), 16, 5, 0.05f));
            ((List)event.getTrades().get(5)).add(new BasicItemListing(new ItemStack((ItemLike)ManorsBountyModItems.BRILLIANT_DIAMOND.get()), new ItemStack((ItemLike)ManorsBountyModItems.SUPER_ANCIENT_MUSHROOM.get()), 5, 5, 0.05f));
        }
        if (event.getType() == VillagerProfession.LIBRARIAN) {
            ((List)event.getTrades().get(4)).add(new BasicItemListing(new ItemStack((ItemLike)Items.EMERALD, 32), new ItemStack((ItemLike)Items.GOLD_INGOT, 4), new ItemStack((ItemLike)ManorsBountyModBlocks.SHIRAZ_CARPET.get()), 10, 5, 0.0f));
        }
    }
}

