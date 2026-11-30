package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.MarbleBowlDisplayItem;
import com.besson.manors_bounty.block.model.MarbleBowlDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class MarbleBowlDisplayItemRenderer
extends GeoItemRenderer<MarbleBowlDisplayItem> {
    public MarbleBowlDisplayItemRenderer() {
        super((GeoModel)new MarbleBowlDisplayModel());
    }

    public RenderType getRenderType(MarbleBowlDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

