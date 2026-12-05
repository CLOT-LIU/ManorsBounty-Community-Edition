package com.besson.manors_bounty.network;

import java.util.function.Supplier;
import com.besson.manors_bounty.ManorsBountyMod;
import com.besson.manors_bounty.event.StringPacketEvent;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkEvent;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class StringPacket {
    private final String msg;

    public StringPacket(FriendlyByteBuf buffer) {
        this.msg = buffer.readUtf();
    }

    public StringPacket(String msg) {
        this.msg = msg;
    }

    public static void buffer(StringPacket message, FriendlyByteBuf buffer) {
        buffer.writeUtf(message.msg);
    }

    public static void handler(StringPacket message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ServerPlayer entity = context.getSender();
            if (entity == null) {
                return;
            }
            MinecraftForge.EVENT_BUS.post((Event)new StringPacketEvent(message.msg, entity));
        });
        context.setPacketHandled(true);
    }

    @SubscribeEvent
    public static void registerMessage(FMLCommonSetupEvent event) {
        ManorsBountyMod.addNetworkMessage(0, StringPacket.class, StringPacket::buffer, StringPacket::new, StringPacket::handler);
    }
}

