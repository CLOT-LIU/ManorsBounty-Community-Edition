package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.EinspannerBlockTileEntity;
import com.besson.manors_bounty.block.model.EinspannerBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class EinspannerBlockTileRenderer
extends GeoBlockRenderer<EinspannerBlockTileEntity> {
    public EinspannerBlockTileRenderer() {
        super((GeoModel)new EinspannerBlockBlockModel());
    }

    public RenderType getRenderType(EinspannerBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

