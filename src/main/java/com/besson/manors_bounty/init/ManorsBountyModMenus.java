package com.besson.manors_bounty.init;

import java.util.Map;
import com.besson.manors_bounty.ManorsBountyMod;
import com.besson.manors_bounty.init.ManorsBountyModScreens;
import com.besson.manors_bounty.network.MenuStateUpdateMessage;
import com.besson.manors_bounty.world.inventory.CabinetGuiMenu;
import com.besson.manors_bounty.world.inventory.DrawerGuiMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class ManorsBountyModMenus {
    public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.MENU_TYPES, (String)"manors_bounty");
    public static final RegistryObject<MenuType<CabinetGuiMenu>> CABINET_GUI = REGISTRY.register("cabinet_gui", () -> IForgeMenuType.create(CabinetGuiMenu::new));
    public static final RegistryObject<MenuType<DrawerGuiMenu>> DRAWER_GUI = REGISTRY.register("drawer_gui", () -> IForgeMenuType.create(DrawerGuiMenu::new));

    public static interface MenuAccessor {
        public Map<String, Object> getMenuState();

        public Map<Integer, Slot> getSlots();

        default public void sendMenuStateUpdate(Player player, int elementType, String name, Object elementState, boolean needClientUpdate) {
            this.getMenuState().put(elementType + ":" + name, elementState);
            if (player instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer)player;
                ManorsBountyMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new MenuStateUpdateMessage(elementType, name, elementState));
            } else if (player.level().isClientSide) {
                Screen screen = Minecraft.getInstance().screen;
                if (screen instanceof ManorsBountyModScreens.ScreenAccessor) {
                    ManorsBountyModScreens.ScreenAccessor accessor = (ManorsBountyModScreens.ScreenAccessor)screen;
                    if (needClientUpdate) {
                        accessor.updateMenuState(elementType, name, elementState);
                    }
                }
                ManorsBountyMod.PACKET_HANDLER.sendToServer(new MenuStateUpdateMessage(elementType, name, elementState));
            }
        }

        default public <T> T getMenuState(int elementType, String name, T defaultValue) {
            try {
                return (T)this.getMenuState().getOrDefault(elementType + ":" + name, defaultValue);
            }
            catch (ClassCastException e) {
                return defaultValue;
            }
        }
    }
}

