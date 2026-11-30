package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.EmmentalCheeseWheelTileEntity;
import com.besson.manors_bounty.block.model.EmmentalCheeseWheelBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class EmmentalCheeseWheelTileRenderer
extends GeoBlockRenderer<EmmentalCheeseWheelTileEntity> {
    public EmmentalCheeseWheelTileRenderer() {
        super((GeoModel)new EmmentalCheeseWheelBlockModel());
    }

    public RenderType getRenderType(EmmentalCheeseWheelTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

