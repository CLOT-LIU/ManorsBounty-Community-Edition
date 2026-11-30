package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.PavlovaCakeTileEntity;
import com.besson.manors_bounty.block.model.PavlovaCakeBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class PavlovaCakeTileRenderer
extends GeoBlockRenderer<PavlovaCakeTileEntity> {
    public PavlovaCakeTileRenderer() {
        super((GeoModel)new PavlovaCakeBlockModel());
    }

    public RenderType getRenderType(PavlovaCakeTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

