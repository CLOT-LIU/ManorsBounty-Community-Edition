package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.OrangeMuffinBlockTileEntity;
import com.besson.manors_bounty.block.model.OrangeMuffinBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class OrangeMuffinBlockTileRenderer
extends GeoBlockRenderer<OrangeMuffinBlockTileEntity> {
    public OrangeMuffinBlockTileRenderer() {
        super((GeoModel)new OrangeMuffinBlockBlockModel());
    }

    public RenderType getRenderType(OrangeMuffinBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

