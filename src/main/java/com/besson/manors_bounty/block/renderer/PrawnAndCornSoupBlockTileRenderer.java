package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.PrawnAndCornSoupBlockTileEntity;
import com.besson.manors_bounty.block.model.PrawnAndCornSoupBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class PrawnAndCornSoupBlockTileRenderer
extends GeoBlockRenderer<PrawnAndCornSoupBlockTileEntity> {
    public PrawnAndCornSoupBlockTileRenderer() {
        super((GeoModel)new PrawnAndCornSoupBlockBlockModel());
    }

    public RenderType getRenderType(PrawnAndCornSoupBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

