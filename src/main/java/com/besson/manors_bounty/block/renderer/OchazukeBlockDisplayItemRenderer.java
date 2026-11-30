package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.OchazukeBlockDisplayItem;
import com.besson.manors_bounty.block.model.OchazukeBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class OchazukeBlockDisplayItemRenderer
extends GeoItemRenderer<OchazukeBlockDisplayItem> {
    public OchazukeBlockDisplayItemRenderer() {
        super((GeoModel)new OchazukeBlockDisplayModel());
    }

    public RenderType getRenderType(OchazukeBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

