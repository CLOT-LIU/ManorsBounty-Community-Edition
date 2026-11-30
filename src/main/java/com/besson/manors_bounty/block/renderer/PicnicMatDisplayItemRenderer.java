package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.PicnicMatDisplayItem;
import com.besson.manors_bounty.block.model.PicnicMatDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PicnicMatDisplayItemRenderer
extends GeoItemRenderer<PicnicMatDisplayItem> {
    public PicnicMatDisplayItemRenderer() {
        super((GeoModel)new PicnicMatDisplayModel());
    }

    public RenderType getRenderType(PicnicMatDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

