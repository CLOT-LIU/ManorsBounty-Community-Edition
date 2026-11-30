package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.FigPuddingBlockTileEntity;
import com.besson.manors_bounty.block.model.FigPuddingBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class FigPuddingBlockTileRenderer
extends GeoBlockRenderer<FigPuddingBlockTileEntity> {
    public FigPuddingBlockTileRenderer() {
        super((GeoModel)new FigPuddingBlockBlockModel());
    }

    public RenderType getRenderType(FigPuddingBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

