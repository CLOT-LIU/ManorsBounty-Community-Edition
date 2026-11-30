package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.SweetBerryCakeDisplayItem;
import com.besson.manors_bounty.block.model.SweetBerryCakeDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class SweetBerryCakeDisplayItemRenderer
extends GeoItemRenderer<SweetBerryCakeDisplayItem> {
    public SweetBerryCakeDisplayItemRenderer() {
        super((GeoModel)new SweetBerryCakeDisplayModel());
    }

    public RenderType getRenderType(SweetBerryCakeDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

