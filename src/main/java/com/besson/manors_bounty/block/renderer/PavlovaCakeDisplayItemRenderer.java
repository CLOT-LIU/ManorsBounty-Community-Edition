package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.PavlovaCakeDisplayItem;
import com.besson.manors_bounty.block.model.PavlovaCakeDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PavlovaCakeDisplayItemRenderer
extends GeoItemRenderer<PavlovaCakeDisplayItem> {
    public PavlovaCakeDisplayItemRenderer() {
        super((GeoModel)new PavlovaCakeDisplayModel());
    }

    public RenderType getRenderType(PavlovaCakeDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

