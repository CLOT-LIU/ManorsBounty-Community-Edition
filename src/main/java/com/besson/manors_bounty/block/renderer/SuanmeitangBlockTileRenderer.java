package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.SuanmeitangBlockTileEntity;
import com.besson.manors_bounty.block.model.SuanmeitangBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class SuanmeitangBlockTileRenderer
extends GeoBlockRenderer<SuanmeitangBlockTileEntity> {
    public SuanmeitangBlockTileRenderer() {
        super((GeoModel)new SuanmeitangBlockBlockModel());
    }

    public RenderType getRenderType(SuanmeitangBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

