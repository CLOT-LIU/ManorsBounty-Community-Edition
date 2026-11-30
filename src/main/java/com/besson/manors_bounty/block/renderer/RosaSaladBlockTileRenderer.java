package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.RosaSaladBlockTileEntity;
import com.besson.manors_bounty.block.model.RosaSaladBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class RosaSaladBlockTileRenderer
extends GeoBlockRenderer<RosaSaladBlockTileEntity> {
    public RosaSaladBlockTileRenderer() {
        super((GeoModel)new RosaSaladBlockBlockModel());
    }

    public RenderType getRenderType(RosaSaladBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

