package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.CherriesPieTileEntity;
import com.besson.manors_bounty.block.model.CherriesPieBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CherriesPieTileRenderer
extends GeoBlockRenderer<CherriesPieTileEntity> {
    public CherriesPieTileRenderer() {
        super((GeoModel)new CherriesPieBlockModel());
    }

    public RenderType getRenderType(CherriesPieTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

