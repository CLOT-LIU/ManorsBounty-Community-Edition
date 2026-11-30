package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.HawaiianPizzaTileEntity;
import com.besson.manors_bounty.block.model.HawaiianPizzaBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class HawaiianPizzaTileRenderer
extends GeoBlockRenderer<HawaiianPizzaTileEntity> {
    public HawaiianPizzaTileRenderer() {
        super((GeoModel)new HawaiianPizzaBlockModel());
    }

    public RenderType getRenderType(HawaiianPizzaTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

