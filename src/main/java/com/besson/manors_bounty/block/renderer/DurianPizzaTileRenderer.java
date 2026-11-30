package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.DurianPizzaTileEntity;
import com.besson.manors_bounty.block.model.DurianPizzaBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class DurianPizzaTileRenderer
extends GeoBlockRenderer<DurianPizzaTileEntity> {
    public DurianPizzaTileRenderer() {
        super((GeoModel)new DurianPizzaBlockModel());
    }

    public RenderType getRenderType(DurianPizzaTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

