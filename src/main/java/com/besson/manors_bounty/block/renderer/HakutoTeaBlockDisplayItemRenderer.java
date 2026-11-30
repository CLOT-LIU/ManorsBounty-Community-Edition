package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.HakutoTeaBlockDisplayItem;
import com.besson.manors_bounty.block.model.HakutoTeaBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class HakutoTeaBlockDisplayItemRenderer
extends GeoItemRenderer<HakutoTeaBlockDisplayItem> {
    public HakutoTeaBlockDisplayItemRenderer() {
        super((GeoModel)new HakutoTeaBlockDisplayModel());
    }

    public RenderType getRenderType(HakutoTeaBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

