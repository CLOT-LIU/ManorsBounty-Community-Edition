package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.PrimaryColorsSaladBlockTileEntity;
import com.besson.manors_bounty.block.model.PrimaryColorsSaladBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class PrimaryColorsSaladBlockTileRenderer
extends GeoBlockRenderer<PrimaryColorsSaladBlockTileEntity> {
    public PrimaryColorsSaladBlockTileRenderer() {
        super((GeoModel)new PrimaryColorsSaladBlockBlockModel());
    }

    public RenderType getRenderType(PrimaryColorsSaladBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

