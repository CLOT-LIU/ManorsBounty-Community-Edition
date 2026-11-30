package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.BlueberryMuffinBlockTileEntity;
import com.besson.manors_bounty.block.model.BlueberryMuffinBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class BlueberryMuffinBlockTileRenderer
extends GeoBlockRenderer<BlueberryMuffinBlockTileEntity> {
    public BlueberryMuffinBlockTileRenderer() {
        super((GeoModel)new BlueberryMuffinBlockBlockModel());
    }

    public RenderType getRenderType(BlueberryMuffinBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

