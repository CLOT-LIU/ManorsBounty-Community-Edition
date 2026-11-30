package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.FigPuddingBlockDisplayItem;
import com.besson.manors_bounty.block.model.FigPuddingBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class FigPuddingBlockDisplayItemRenderer
extends GeoItemRenderer<FigPuddingBlockDisplayItem> {
    public FigPuddingBlockDisplayItemRenderer() {
        super((GeoModel)new FigPuddingBlockDisplayModel());
    }

    public RenderType getRenderType(FigPuddingBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

