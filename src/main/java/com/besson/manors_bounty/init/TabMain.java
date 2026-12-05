package com.besson.manors_bounty.init;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

public class TabMain {
        public static final RegistryObject<CreativeModeTab> MANORS_BOUNTY = ManorsBountyModTabs.REGISTRY.register("manors_bounty", () -> CreativeModeTab.builder().title((Component)Component.translatable((String)"item_group.manors_bounty.manors_bounty")).icon(() -> new ItemStack((ItemLike)ItemsPlain.MAIN_ICON_ITEM.get())).displayItems((parameters, tabData) -> {
            tabData.accept((ItemLike)ItemsPlain.BRESSE_CHICKEN_SPAWN_EGG.get());
            tabData.accept((ItemLike)ItemsPlain.MALLARD_DUCK_SPAWN_EGG.get());
            tabData.accept((ItemLike)ItemsPlain.TURKEY_SPAWN_EGG.get());
            tabData.accept((ItemLike)((Block)BlocksPart5.HAY_NEST.get()).asItem());
            tabData.accept((ItemLike)((Block)BlocksPart5.EGG_INCUBATOR.get()).asItem());
            tabData.accept((ItemLike)ItemsPlain.SNOW_DYE.get());
            tabData.accept((ItemLike)ItemsPlain.LAVENDER_DYE.get());
            tabData.accept((ItemLike)ItemsPlain.TURQUOISE_DYE.get());
            tabData.accept((ItemLike)ItemsPlain.CREATIVITY_MECHANISM.get());
            tabData.accept((ItemLike)ItemsFood.CAKE_TONGS.get());
            tabData.accept((ItemLike)ItemsPlain.KITCHEN_KNIFE.get());
            tabData.accept((ItemLike)ItemsPlain.ROLLING_PIN.get());
            tabData.accept((ItemLike)ItemsPlain.BONE_SICKLE.get());
            tabData.accept((ItemLike)ItemsPlain.IRIDIUM_SICKLE.get());
            tabData.accept((ItemLike)ItemsTool.CHEF_HAT_HELMET.get());
            tabData.accept((ItemLike)ItemsTool.BERRUKS_PARTY_HAT_HELMET.get());
            tabData.accept((ItemLike)ItemsTool.PASTRY_CHEF_HAT_HELMET.get());
        }).build());

    public static void init() {
    }
}
