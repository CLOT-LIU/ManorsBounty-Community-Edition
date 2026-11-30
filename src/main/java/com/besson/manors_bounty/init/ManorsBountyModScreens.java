package com.besson.manors_bounty.init;

import com.besson.manors_bounty.client.gui.CabinetGuiScreen;
import com.besson.manors_bounty.client.gui.DrawerGuiScreen;
import com.besson.manors_bounty.init.ManorsBountyModMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class ManorsBountyModScreens {
    @SubscribeEvent
    public static void clientLoad(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register((MenuType)((MenuType)ManorsBountyModMenus.CABINET_GUI.get()), CabinetGuiScreen::new);
            MenuScreens.register((MenuType)((MenuType)ManorsBountyModMenus.DRAWER_GUI.get()), DrawerGuiScreen::new);
        });
    }

    public static interface ScreenAccessor {
        public void updateMenuState(int var1, String var2, Object var3);
    }
}

