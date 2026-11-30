package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.CitrusBavaroisBlockTileEntity;
import com.besson.manors_bounty.block.model.CitrusBavaroisBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CitrusBavaroisBlockTileRenderer
extends GeoBlockRenderer<CitrusBavaroisBlockTileEntity> {
    public CitrusBavaroisBlockTileRenderer() {
        super((GeoModel)new CitrusBavaroisBlockBlockModel());
    }

    public RenderType getRenderType(CitrusBavaroisBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

