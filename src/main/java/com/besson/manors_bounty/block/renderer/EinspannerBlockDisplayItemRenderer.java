package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.EinspannerBlockDisplayItem;
import com.besson.manors_bounty.block.model.EinspannerBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class EinspannerBlockDisplayItemRenderer
extends GeoItemRenderer<EinspannerBlockDisplayItem> {
    public EinspannerBlockDisplayItemRenderer() {
        super((GeoModel)new EinspannerBlockDisplayModel());
    }

    public RenderType getRenderType(EinspannerBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

