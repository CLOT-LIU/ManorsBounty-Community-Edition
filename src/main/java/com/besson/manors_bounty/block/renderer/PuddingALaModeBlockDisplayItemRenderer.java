package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.PuddingALaModeBlockDisplayItem;
import com.besson.manors_bounty.block.model.PuddingALaModeBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PuddingALaModeBlockDisplayItemRenderer
extends GeoItemRenderer<PuddingALaModeBlockDisplayItem> {
    public PuddingALaModeBlockDisplayItemRenderer() {
        super((GeoModel)new PuddingALaModeBlockDisplayModel());
    }

    public RenderType getRenderType(PuddingALaModeBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

