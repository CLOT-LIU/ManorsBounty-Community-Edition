package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.SupremePizzaTileEntity;
import com.besson.manors_bounty.block.model.SupremePizzaBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class SupremePizzaTileRenderer
extends GeoBlockRenderer<SupremePizzaTileEntity> {
    public SupremePizzaTileRenderer() {
        super((GeoModel)new SupremePizzaBlockModel());
    }

    public RenderType getRenderType(SupremePizzaTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

