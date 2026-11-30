package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.MagicCircleCarpetTileEntity;
import com.besson.manors_bounty.block.model.MagicCircleCarpetBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class MagicCircleCarpetTileRenderer
extends GeoBlockRenderer<MagicCircleCarpetTileEntity> {
    public MagicCircleCarpetTileRenderer() {
        super((GeoModel)new MagicCircleCarpetBlockModel());
    }

    public RenderType getRenderType(MagicCircleCarpetTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

