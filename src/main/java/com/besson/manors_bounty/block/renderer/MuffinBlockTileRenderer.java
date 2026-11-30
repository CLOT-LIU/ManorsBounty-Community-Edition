package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.MuffinBlockTileEntity;
import com.besson.manors_bounty.block.model.MuffinBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class MuffinBlockTileRenderer
extends GeoBlockRenderer<MuffinBlockTileEntity> {
    public MuffinBlockTileRenderer() {
        super((GeoModel)new MuffinBlockBlockModel());
    }

    public RenderType getRenderType(MuffinBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

