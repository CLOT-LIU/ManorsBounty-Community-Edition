package com.besson.manors_bounty.block.listener;

import com.besson.manors_bounty.block.renderer.EggIncubatorBlockEntityRenderer;
import com.besson.manors_bounty.block.renderer.HayNestBlockEntityRenderer;
import com.besson.manors_bounty.block.renderer.PlateBlockEntityRenderer;
import com.besson.manors_bounty.init.ManorsBountyModBlockEntities;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid="manors_bounty", bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class PlateRendererHandler {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer((BlockEntityType)ManorsBountyModBlockEntities.PLATE.get(), PlateBlockEntityRenderer::new);
        event.registerBlockEntityRenderer((BlockEntityType)ManorsBountyModBlockEntities.FRUITWOOD_PLATE.get(), PlateBlockEntityRenderer::new);
        event.registerBlockEntityRenderer((BlockEntityType)ManorsBountyModBlockEntities.HAY_NEST.get(), HayNestBlockEntityRenderer::new);
        event.registerBlockEntityRenderer((BlockEntityType)ManorsBountyModBlockEntities.EGG_INCUBATOR.get(), EggIncubatorBlockEntityRenderer::new);
    }
}

