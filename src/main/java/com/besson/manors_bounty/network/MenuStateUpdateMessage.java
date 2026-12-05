package com.besson.manors_bounty.network;

import java.util.function.Supplier;
import com.besson.manors_bounty.ManorsBountyMod;
import com.besson.manors_bounty.init.ManorsBountyModMenus;
import com.besson.manors_bounty.init.ManorsBountyModScreens;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkEvent;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class MenuStateUpdateMessage {
    private final int elementType;
    private final String name;
    private final Object elementState;

    public MenuStateUpdateMessage(int elementType, String name, Object elementState) {
        this.elementType = elementType;
        this.name = name;
        this.elementState = elementState;
    }

    public MenuStateUpdateMessage(FriendlyByteBuf buffer) {
        this.elementType = buffer.readInt();
        this.name = buffer.readUtf();
        Object elementState = null;
        if (this.elementType == 0) {
            elementState = buffer.readUtf();
        } else if (this.elementType == 1) {
            elementState = buffer.readBoolean();
        } else if (this.elementType == 2) {
            elementState = buffer.readDouble();
        }
        this.elementState = elementState;
    }

    public static void buffer(MenuStateUpdateMessage message, FriendlyByteBuf buffer) {
        Object object;
        buffer.writeInt(message.elementType);
        buffer.writeUtf(message.name);
        if (message.elementType == 0) {
            buffer.writeUtf((String)message.elementState);
        } else if (message.elementType == 1) {
            buffer.writeBoolean(((Boolean)message.elementState).booleanValue());
        } else if (message.elementType == 2 && (object = message.elementState) instanceof Number) {
            Number n = (Number)object;
            buffer.writeDouble(n.doubleValue());
        }
    }

    public static void handler(MenuStateUpdateMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        String string;
        Object object;
        if (message.name.length() > 256 || (object = message.elementState) instanceof String && (string = (String)object).length() > 8192) {
            return;
        }
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            AbstractContainerMenu patt2231$temp = context.getSender().containerMenu;
            if (patt2231$temp instanceof ManorsBountyModMenus.MenuAccessor) {
                Screen patt2475$temp;
                ManorsBountyModMenus.MenuAccessor menu = (ManorsBountyModMenus.MenuAccessor)patt2231$temp;
                menu.getMenuState().put(message.elementType + ":" + message.name, message.elementState);
                if (!context.getDirection().getReceptionSide().isServer() && (patt2475$temp = Minecraft.getInstance().screen) instanceof ManorsBountyModScreens.ScreenAccessor) {
                    ManorsBountyModScreens.ScreenAccessor accessor = (ManorsBountyModScreens.ScreenAccessor)patt2475$temp;
                    accessor.updateMenuState(message.elementType, message.name, message.elementState);
                }
            }
        });
        context.setPacketHandled(true);
    }

    @SubscribeEvent
    public static void registerMessage(FMLCommonSetupEvent event) {
        ManorsBountyMod.addNetworkMessage(5, MenuStateUpdateMessage.class, MenuStateUpdateMessage::buffer, MenuStateUpdateMessage::new, MenuStateUpdateMessage::handler);
    }
}

