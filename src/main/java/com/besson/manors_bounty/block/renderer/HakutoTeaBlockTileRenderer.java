package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.HakutoTeaBlockTileEntity;
import com.besson.manors_bounty.block.model.HakutoTeaBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class HakutoTeaBlockTileRenderer
extends GeoBlockRenderer<HakutoTeaBlockTileEntity> {
    public HakutoTeaBlockTileRenderer() {
        super((GeoModel)new HakutoTeaBlockBlockModel());
    }

    public RenderType getRenderType(HakutoTeaBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

