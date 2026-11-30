package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.ChorusFlowerJellyCakeTileEntity;
import com.besson.manors_bounty.block.model.ChorusFlowerJellyCakeBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class ChorusFlowerJellyCakeTileRenderer
extends GeoBlockRenderer<ChorusFlowerJellyCakeTileEntity> {
    public ChorusFlowerJellyCakeTileRenderer() {
        super((GeoModel)new ChorusFlowerJellyCakeBlockModel());
    }

    public RenderType getRenderType(ChorusFlowerJellyCakeTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

