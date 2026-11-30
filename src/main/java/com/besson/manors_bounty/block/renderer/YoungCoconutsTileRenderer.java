package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.YoungCoconutsTileEntity;
import com.besson.manors_bounty.block.model.YoungCoconutsBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class YoungCoconutsTileRenderer
extends GeoBlockRenderer<YoungCoconutsTileEntity> {
    public YoungCoconutsTileRenderer() {
        super((GeoModel)new YoungCoconutsBlockModel());
    }

    public RenderType getRenderType(YoungCoconutsTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

