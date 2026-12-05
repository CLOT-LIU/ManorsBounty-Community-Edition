package com.besson.manors_bounty.init;

import com.besson.manors_bounty.item.BerruksPartyHatItem;
import com.besson.manors_bounty.item.ChefHatItem;
import com.besson.manors_bounty.item.ChristmasHatItem;
import com.besson.manors_bounty.item.MinerHatItem;
import com.besson.manors_bounty.item.PastryChefHatItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class ItemsTool {
    private static final DeferredRegister<Item> REGISTRY = ManorsBountyModItems.REGISTRY;
    public static final RegistryObject<Item> CHEF_HAT_HELMET = REGISTRY.register("chef_hat_helmet", () -> new ChefHatItem.Helmet());
    public static final RegistryObject<Item> CHRISTMAS_HAT_HELMET = REGISTRY.register("christmas_hat_helmet", () -> new ChristmasHatItem.Helmet());
    public static final RegistryObject<Item> MINER_HAT_HELMET = REGISTRY.register("miner_hat_helmet", () -> new MinerHatItem.Helmet());
    public static final RegistryObject<Item> BERRUKS_PARTY_HAT_HELMET = REGISTRY.register("berruks_party_hat_helmet", () -> new BerruksPartyHatItem.Helmet());
    public static final RegistryObject<Item> PASTRY_CHEF_HAT_HELMET = REGISTRY.register("pastry_chef_hat_helmet", () -> new PastryChefHatItem.Helmet());

    public static void init() {
    }
}
