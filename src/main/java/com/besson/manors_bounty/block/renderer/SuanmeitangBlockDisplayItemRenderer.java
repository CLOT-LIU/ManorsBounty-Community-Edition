package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.SuanmeitangBlockDisplayItem;
import com.besson.manors_bounty.block.model.SuanmeitangBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class SuanmeitangBlockDisplayItemRenderer
extends GeoItemRenderer<SuanmeitangBlockDisplayItem> {
    public SuanmeitangBlockDisplayItemRenderer() {
        super((GeoModel)new SuanmeitangBlockDisplayModel());
    }

    public RenderType getRenderType(SuanmeitangBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

