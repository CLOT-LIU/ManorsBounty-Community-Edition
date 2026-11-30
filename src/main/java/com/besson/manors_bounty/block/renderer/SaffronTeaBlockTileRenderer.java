package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.SaffronTeaBlockTileEntity;
import com.besson.manors_bounty.block.model.SaffronTeaBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class SaffronTeaBlockTileRenderer
extends GeoBlockRenderer<SaffronTeaBlockTileEntity> {
    public SaffronTeaBlockTileRenderer() {
        super((GeoModel)new SaffronTeaBlockBlockModel());
    }

    public RenderType getRenderType(SaffronTeaBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

