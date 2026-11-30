package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.GreenTeaBlockTileEntity;
import com.besson.manors_bounty.block.model.GreenTeaBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class GreenTeaBlockTileRenderer
extends GeoBlockRenderer<GreenTeaBlockTileEntity> {
    public GreenTeaBlockTileRenderer() {
        super((GeoModel)new GreenTeaBlockBlockModel());
    }

    public RenderType getRenderType(GreenTeaBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

