package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.HalfOfCoconutBlockDisplayItem;
import com.besson.manors_bounty.block.model.HalfOfCoconutBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class HalfOfCoconutBlockDisplayItemRenderer
extends GeoItemRenderer<HalfOfCoconutBlockDisplayItem> {
    public HalfOfCoconutBlockDisplayItemRenderer() {
        super((GeoModel)new HalfOfCoconutBlockDisplayModel());
    }

    public RenderType getRenderType(HalfOfCoconutBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

