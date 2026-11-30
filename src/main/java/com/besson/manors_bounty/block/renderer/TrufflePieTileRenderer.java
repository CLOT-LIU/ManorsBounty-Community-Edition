package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.TrufflePieTileEntity;
import com.besson.manors_bounty.block.model.TrufflePieBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class TrufflePieTileRenderer
extends GeoBlockRenderer<TrufflePieTileEntity> {
    public TrufflePieTileRenderer() {
        super((GeoModel)new TrufflePieBlockModel());
    }

    public RenderType getRenderType(TrufflePieTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

