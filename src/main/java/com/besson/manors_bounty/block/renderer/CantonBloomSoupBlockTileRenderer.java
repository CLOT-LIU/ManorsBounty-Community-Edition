package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.CantonBloomSoupBlockTileEntity;
import com.besson.manors_bounty.block.model.CantonBloomSoupBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CantonBloomSoupBlockTileRenderer
extends GeoBlockRenderer<CantonBloomSoupBlockTileEntity> {
    public CantonBloomSoupBlockTileRenderer() {
        super((GeoModel)new CantonBloomSoupBlockBlockModel());
    }

    public RenderType getRenderType(CantonBloomSoupBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

