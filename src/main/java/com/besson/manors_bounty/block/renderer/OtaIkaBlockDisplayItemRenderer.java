package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.OtaIkaBlockDisplayItem;
import com.besson.manors_bounty.block.model.OtaIkaBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class OtaIkaBlockDisplayItemRenderer
extends GeoItemRenderer<OtaIkaBlockDisplayItem> {
    public OtaIkaBlockDisplayItemRenderer() {
        super((GeoModel)new OtaIkaBlockDisplayModel());
    }

    public RenderType getRenderType(OtaIkaBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

