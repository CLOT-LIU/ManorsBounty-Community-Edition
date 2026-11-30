package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.CaramelChocolateCakeTileEntity;
import com.besson.manors_bounty.block.model.CaramelChocolateCakeBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CaramelChocolateCakeTileRenderer
extends GeoBlockRenderer<CaramelChocolateCakeTileEntity> {
    public CaramelChocolateCakeTileRenderer() {
        super((GeoModel)new CaramelChocolateCakeBlockModel());
    }

    public RenderType getRenderType(CaramelChocolateCakeTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

