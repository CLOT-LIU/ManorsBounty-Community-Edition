package com.besson.manors_bounty.init;

import com.mojang.serialization.Codec;
import com.besson.manors_bounty.lootmodifier.FishLootModifierLootModifier;
import net.minecraft.resources.ResourceKey;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class ManorsBountyModLootModifiers {
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> GLM = DeferredRegister.create((ResourceKey)ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, (String)"manors_bounty");
    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> FISH_LOOT_MODIFIER = GLM.register("fish_loot_modifier", FishLootModifierLootModifier.CODEC);

    @SubscribeEvent
    public static void register(FMLConstructModEvent event) {
        event.enqueueWork(() -> GLM.register(FMLJavaModLoadingContext.get().getModEventBus()));
    }
}

