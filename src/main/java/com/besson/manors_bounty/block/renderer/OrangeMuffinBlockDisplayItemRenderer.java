package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.OrangeMuffinBlockDisplayItem;
import com.besson.manors_bounty.block.model.OrangeMuffinBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class OrangeMuffinBlockDisplayItemRenderer
extends GeoItemRenderer<OrangeMuffinBlockDisplayItem> {
    public OrangeMuffinBlockDisplayItemRenderer() {
        super((GeoModel)new OrangeMuffinBlockDisplayModel());
    }

    public RenderType getRenderType(OrangeMuffinBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

