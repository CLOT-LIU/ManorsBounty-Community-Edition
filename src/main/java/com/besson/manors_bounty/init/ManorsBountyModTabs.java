package com.besson.manors_bounty.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;

/**
 * 创造模式物品栏总入口。
 * 各分类页签分散在 TabMain / TabBuilding / TabNatural / TabProcessed 中。
 */
public class ManorsBountyModTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create((ResourceKey) Registries.CREATIVE_MODE_TAB, (String) "manors_bounty");

    static {
        TabMain.init();
        TabBuilding.init();
        TabNatural.init();
        TabProcessed.init();
    }
}
