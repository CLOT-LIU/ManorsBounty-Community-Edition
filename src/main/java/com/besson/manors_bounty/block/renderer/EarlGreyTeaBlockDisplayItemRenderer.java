package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.EarlGreyTeaBlockDisplayItem;
import com.besson.manors_bounty.block.model.EarlGreyTeaBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class EarlGreyTeaBlockDisplayItemRenderer
extends GeoItemRenderer<EarlGreyTeaBlockDisplayItem> {
    public EarlGreyTeaBlockDisplayItemRenderer() {
        super((GeoModel)new EarlGreyTeaBlockDisplayModel());
    }

    public RenderType getRenderType(EarlGreyTeaBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

