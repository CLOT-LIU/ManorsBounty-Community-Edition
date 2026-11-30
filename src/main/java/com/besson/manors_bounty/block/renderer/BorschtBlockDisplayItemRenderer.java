package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.BorschtBlockDisplayItem;
import com.besson.manors_bounty.block.model.BorschtBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class BorschtBlockDisplayItemRenderer
extends GeoItemRenderer<BorschtBlockDisplayItem> {
    public BorschtBlockDisplayItemRenderer() {
        super((GeoModel)new BorschtBlockDisplayModel());
    }

    public RenderType getRenderType(BorschtBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

