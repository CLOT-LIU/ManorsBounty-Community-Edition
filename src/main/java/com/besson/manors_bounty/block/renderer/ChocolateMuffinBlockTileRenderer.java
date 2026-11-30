package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.ChocolateMuffinBlockTileEntity;
import com.besson.manors_bounty.block.model.ChocolateMuffinBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class ChocolateMuffinBlockTileRenderer
extends GeoBlockRenderer<ChocolateMuffinBlockTileEntity> {
    public ChocolateMuffinBlockTileRenderer() {
        super((GeoModel)new ChocolateMuffinBlockBlockModel());
    }

    public RenderType getRenderType(ChocolateMuffinBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

