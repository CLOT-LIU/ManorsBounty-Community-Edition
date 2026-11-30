package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.BorschtBlockTileEntity;
import com.besson.manors_bounty.block.model.BorschtBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class BorschtBlockTileRenderer
extends GeoBlockRenderer<BorschtBlockTileEntity> {
    public BorschtBlockTileRenderer() {
        super((GeoModel)new BorschtBlockBlockModel());
    }

    public RenderType getRenderType(BorschtBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

