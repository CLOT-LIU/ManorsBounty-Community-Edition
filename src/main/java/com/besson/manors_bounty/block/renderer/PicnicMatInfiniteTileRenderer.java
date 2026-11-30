package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.PicnicMatInfiniteTileEntity;
import com.besson.manors_bounty.block.model.PicnicMatInfiniteBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class PicnicMatInfiniteTileRenderer
extends GeoBlockRenderer<PicnicMatInfiniteTileEntity> {
    public PicnicMatInfiniteTileRenderer() {
        super((GeoModel)new PicnicMatInfiniteBlockModel());
    }

    public RenderType getRenderType(PicnicMatInfiniteTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

