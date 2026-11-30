package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.PrawnAndCornSoupBlockDisplayItem;
import com.besson.manors_bounty.block.model.PrawnAndCornSoupBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PrawnAndCornSoupBlockDisplayItemRenderer
extends GeoItemRenderer<PrawnAndCornSoupBlockDisplayItem> {
    public PrawnAndCornSoupBlockDisplayItemRenderer() {
        super((GeoModel)new PrawnAndCornSoupBlockDisplayModel());
    }

    public RenderType getRenderType(PrawnAndCornSoupBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

