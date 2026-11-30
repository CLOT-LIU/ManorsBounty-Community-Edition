package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.PancakeBlockTileEntity;
import com.besson.manors_bounty.block.model.PancakeBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class PancakeBlockTileRenderer
extends GeoBlockRenderer<PancakeBlockTileEntity> {
    public PancakeBlockTileRenderer() {
        super((GeoModel)new PancakeBlockBlockModel());
    }

    public RenderType getRenderType(PancakeBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

