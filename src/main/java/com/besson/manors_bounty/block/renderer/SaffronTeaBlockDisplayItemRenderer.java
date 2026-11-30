package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.SaffronTeaBlockDisplayItem;
import com.besson.manors_bounty.block.model.SaffronTeaBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class SaffronTeaBlockDisplayItemRenderer
extends GeoItemRenderer<SaffronTeaBlockDisplayItem> {
    public SaffronTeaBlockDisplayItemRenderer() {
        super((GeoModel)new SaffronTeaBlockDisplayModel());
    }

    public RenderType getRenderType(SaffronTeaBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

