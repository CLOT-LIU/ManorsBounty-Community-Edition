package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.YoungCoconutsDisplayItem;
import com.besson.manors_bounty.block.model.YoungCoconutsDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class YoungCoconutsDisplayItemRenderer
extends GeoItemRenderer<YoungCoconutsDisplayItem> {
    public YoungCoconutsDisplayItemRenderer() {
        super((GeoModel)new YoungCoconutsDisplayModel());
    }

    public RenderType getRenderType(YoungCoconutsDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

