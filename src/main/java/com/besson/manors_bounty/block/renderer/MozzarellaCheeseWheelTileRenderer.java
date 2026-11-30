package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.MozzarellaCheeseWheelTileEntity;
import com.besson.manors_bounty.block.model.MozzarellaCheeseWheelBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class MozzarellaCheeseWheelTileRenderer
extends GeoBlockRenderer<MozzarellaCheeseWheelTileEntity> {
    public MozzarellaCheeseWheelTileRenderer() {
        super((GeoModel)new MozzarellaCheeseWheelBlockModel());
    }

    public RenderType getRenderType(MozzarellaCheeseWheelTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

