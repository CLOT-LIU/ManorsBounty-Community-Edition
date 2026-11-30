package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.GreenTeaBlockDisplayItem;
import com.besson.manors_bounty.block.model.GreenTeaBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class GreenTeaBlockDisplayItemRenderer
extends GeoItemRenderer<GreenTeaBlockDisplayItem> {
    public GreenTeaBlockDisplayItemRenderer() {
        super((GeoModel)new GreenTeaBlockDisplayModel());
    }

    public RenderType getRenderType(GreenTeaBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

