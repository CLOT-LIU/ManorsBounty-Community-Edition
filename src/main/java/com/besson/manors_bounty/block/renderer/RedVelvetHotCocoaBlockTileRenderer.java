package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.RedVelvetHotCocoaBlockTileEntity;
import com.besson.manors_bounty.block.model.RedVelvetHotCocoaBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class RedVelvetHotCocoaBlockTileRenderer
extends GeoBlockRenderer<RedVelvetHotCocoaBlockTileEntity> {
    public RedVelvetHotCocoaBlockTileRenderer() {
        super((GeoModel)new RedVelvetHotCocoaBlockBlockModel());
    }

    public RenderType getRenderType(RedVelvetHotCocoaBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

