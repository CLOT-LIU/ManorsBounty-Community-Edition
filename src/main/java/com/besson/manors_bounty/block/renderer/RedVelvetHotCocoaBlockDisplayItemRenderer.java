package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.RedVelvetHotCocoaBlockDisplayItem;
import com.besson.manors_bounty.block.model.RedVelvetHotCocoaBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class RedVelvetHotCocoaBlockDisplayItemRenderer
extends GeoItemRenderer<RedVelvetHotCocoaBlockDisplayItem> {
    public RedVelvetHotCocoaBlockDisplayItemRenderer() {
        super((GeoModel)new RedVelvetHotCocoaBlockDisplayModel());
    }

    public RenderType getRenderType(RedVelvetHotCocoaBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

