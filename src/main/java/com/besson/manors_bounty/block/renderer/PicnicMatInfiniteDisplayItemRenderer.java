package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.PicnicMatInfiniteDisplayItem;
import com.besson.manors_bounty.block.model.PicnicMatInfiniteDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PicnicMatInfiniteDisplayItemRenderer
extends GeoItemRenderer<PicnicMatInfiniteDisplayItem> {
    public PicnicMatInfiniteDisplayItemRenderer() {
        super((GeoModel)new PicnicMatInfiniteDisplayModel());
    }

    public RenderType getRenderType(PicnicMatInfiniteDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

