package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.SweetBerryCakeTileEntity;
import com.besson.manors_bounty.block.model.SweetBerryCakeBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class SweetBerryCakeTileRenderer
extends GeoBlockRenderer<SweetBerryCakeTileEntity> {
    public SweetBerryCakeTileRenderer() {
        super((GeoModel)new SweetBerryCakeBlockModel());
    }

    public RenderType getRenderType(SweetBerryCakeTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

