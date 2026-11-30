package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.CantonBloomSoupBlockDisplayItem;
import com.besson.manors_bounty.block.model.CantonBloomSoupBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class CantonBloomSoupBlockDisplayItemRenderer
extends GeoItemRenderer<CantonBloomSoupBlockDisplayItem> {
    public CantonBloomSoupBlockDisplayItemRenderer() {
        super((GeoModel)new CantonBloomSoupBlockDisplayModel());
    }

    public RenderType getRenderType(CantonBloomSoupBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

