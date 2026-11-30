package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.CheddarCheeseWheelTileEntity;
import com.besson.manors_bounty.block.model.CheddarCheeseWheelBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CheddarCheeseWheelTileRenderer
extends GeoBlockRenderer<CheddarCheeseWheelTileEntity> {
    public CheddarCheeseWheelTileRenderer() {
        super((GeoModel)new CheddarCheeseWheelBlockModel());
    }

    public RenderType getRenderType(CheddarCheeseWheelTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

