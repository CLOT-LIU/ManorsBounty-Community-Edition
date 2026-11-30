package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.HoundstoothInfiniteCarpetTileEntity;
import com.besson.manors_bounty.block.model.HoundstoothInfiniteCarpetBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class HoundstoothInfiniteCarpetTileRenderer
extends GeoBlockRenderer<HoundstoothInfiniteCarpetTileEntity> {
    public HoundstoothInfiniteCarpetTileRenderer() {
        super((GeoModel)new HoundstoothInfiniteCarpetBlockModel());
    }

    public RenderType getRenderType(HoundstoothInfiniteCarpetTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

