package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.MarbleBowlTileEntity;
import com.besson.manors_bounty.block.model.MarbleBowlBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class MarbleBowlTileRenderer
extends GeoBlockRenderer<MarbleBowlTileEntity> {
    public MarbleBowlTileRenderer() {
        super((GeoModel)new MarbleBowlBlockModel());
    }

    public RenderType getRenderType(MarbleBowlTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

