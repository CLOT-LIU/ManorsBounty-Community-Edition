package com.besson.manors_bounty.init;

import com.besson.manors_bounty.client.renderer.BresseChickenRenderer;
import com.besson.manors_bounty.client.renderer.MallardDuckRenderer;
import com.besson.manors_bounty.client.renderer.TurkeyRenderer;
import com.besson.manors_bounty.init.ManorsBountyModEntities;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class ManorsBountyModEntityRenderers {
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer((EntityType)ManorsBountyModEntities.LOVE_SPECTRUM_RED.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer((EntityType)ManorsBountyModEntities.LOVE_SPECTRUM_YELLOW.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer((EntityType)ManorsBountyModEntities.LOVE_SPECTRUM_BLUE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer((EntityType)ManorsBountyModEntities.MALLARD_DUCK.get(), MallardDuckRenderer::new);
        event.registerEntityRenderer((EntityType)ManorsBountyModEntities.BRESSE_CHICKEN.get(), BresseChickenRenderer::new);
        event.registerEntityRenderer((EntityType)ManorsBountyModEntities.TURKEY.get(), TurkeyRenderer::new);
        event.registerEntityRenderer((EntityType)ManorsBountyModEntities.THROWN_BRESSE_CHICKEN_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer((EntityType)ManorsBountyModEntities.THROWN_MALLARD_DUCK_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer((EntityType)ManorsBountyModEntities.THROWN_TURKEY_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer((EntityType)ManorsBountyModEntities.THROWN_GOLD_BRESSE_CHICKEN_EGG.get(), ThrownItemRenderer::new);
    }
}

