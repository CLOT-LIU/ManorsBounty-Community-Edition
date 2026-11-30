package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.PepperoniPizzaTileEntity;
import com.besson.manors_bounty.block.model.PepperoniPizzaBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class PepperoniPizzaTileRenderer
extends GeoBlockRenderer<PepperoniPizzaTileEntity> {
    public PepperoniPizzaTileRenderer() {
        super((GeoModel)new PepperoniPizzaBlockModel());
    }

    public RenderType getRenderType(PepperoniPizzaTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

