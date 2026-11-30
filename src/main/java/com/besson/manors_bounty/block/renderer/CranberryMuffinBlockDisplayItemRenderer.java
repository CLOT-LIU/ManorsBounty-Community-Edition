package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.CranberryMuffinBlockDisplayItem;
import com.besson.manors_bounty.block.model.CranberryMuffinBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class CranberryMuffinBlockDisplayItemRenderer
extends GeoItemRenderer<CranberryMuffinBlockDisplayItem> {
    public CranberryMuffinBlockDisplayItemRenderer() {
        super((GeoModel)new CranberryMuffinBlockDisplayModel());
    }

    public RenderType getRenderType(CranberryMuffinBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

