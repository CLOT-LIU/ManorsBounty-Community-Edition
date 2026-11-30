package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.MuffinBlockDisplayItem;
import com.besson.manors_bounty.block.model.MuffinBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class MuffinBlockDisplayItemRenderer
extends GeoItemRenderer<MuffinBlockDisplayItem> {
    public MuffinBlockDisplayItemRenderer() {
        super((GeoModel)new MuffinBlockDisplayModel());
    }

    public RenderType getRenderType(MuffinBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

