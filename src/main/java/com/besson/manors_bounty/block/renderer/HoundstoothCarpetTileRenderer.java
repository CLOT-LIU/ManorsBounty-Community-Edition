package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.HoundstoothCarpetTileEntity;
import com.besson.manors_bounty.block.model.HoundstoothCarpetBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class HoundstoothCarpetTileRenderer
extends GeoBlockRenderer<HoundstoothCarpetTileEntity> {
    public HoundstoothCarpetTileRenderer() {
        super((GeoModel)new HoundstoothCarpetBlockModel());
    }

    public RenderType getRenderType(HoundstoothCarpetTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

