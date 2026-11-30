package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.OchazukeBlockTileEntity;
import com.besson.manors_bounty.block.model.OchazukeBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class OchazukeBlockTileRenderer
extends GeoBlockRenderer<OchazukeBlockTileEntity> {
    public OchazukeBlockTileRenderer() {
        super((GeoModel)new OchazukeBlockBlockModel());
    }

    public RenderType getRenderType(OchazukeBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

