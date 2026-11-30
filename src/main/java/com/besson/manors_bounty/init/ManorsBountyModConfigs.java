package com.besson.manors_bounty.init;

import com.besson.manors_bounty.configuration.CommonConfigConfiguration;
import com.besson.manors_bounty.configuration.FruitsEffectConfigConfiguration;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.IConfigSpec;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;

@Mod.EventBusSubscriber(modid="manors_bounty", bus=Mod.EventBusSubscriber.Bus.MOD)
public class ManorsBountyModConfigs {
    @SubscribeEvent
    public static void register(FMLConstructModEvent event) {
        event.enqueueWork(() -> {
            ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, (IConfigSpec)FruitsEffectConfigConfiguration.SPEC, "manors_bounty.fruit_effect_config_new.toml");
            ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, (IConfigSpec)CommonConfigConfiguration.SPEC, "manors_bounty.common_config.toml");
        });
    }
}

