package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.PrimaryColorsSaladBlockDisplayItem;
import com.besson.manors_bounty.block.model.PrimaryColorsSaladBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PrimaryColorsSaladBlockDisplayItemRenderer
extends GeoItemRenderer<PrimaryColorsSaladBlockDisplayItem> {
    public PrimaryColorsSaladBlockDisplayItemRenderer() {
        super((GeoModel)new PrimaryColorsSaladBlockDisplayModel());
    }

    public RenderType getRenderType(PrimaryColorsSaladBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

