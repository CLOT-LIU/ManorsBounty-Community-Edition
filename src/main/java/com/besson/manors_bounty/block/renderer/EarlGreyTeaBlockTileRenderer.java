package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.EarlGreyTeaBlockTileEntity;
import com.besson.manors_bounty.block.model.EarlGreyTeaBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class EarlGreyTeaBlockTileRenderer
extends GeoBlockRenderer<EarlGreyTeaBlockTileEntity> {
    public EarlGreyTeaBlockTileRenderer() {
        super((GeoModel)new EarlGreyTeaBlockBlockModel());
    }

    public RenderType getRenderType(EarlGreyTeaBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

