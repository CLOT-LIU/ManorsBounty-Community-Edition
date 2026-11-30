package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.BlackTeaBlockTileEntity;
import com.besson.manors_bounty.block.model.BlackTeaBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class BlackTeaBlockTileRenderer
extends GeoBlockRenderer<BlackTeaBlockTileEntity> {
    public BlackTeaBlockTileRenderer() {
        super((GeoModel)new BlackTeaBlockBlockModel());
    }

    public RenderType getRenderType(BlackTeaBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

