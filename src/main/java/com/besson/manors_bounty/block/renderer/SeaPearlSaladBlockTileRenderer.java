package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.SeaPearlSaladBlockTileEntity;
import com.besson.manors_bounty.block.model.SeaPearlSaladBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class SeaPearlSaladBlockTileRenderer
extends GeoBlockRenderer<SeaPearlSaladBlockTileEntity> {
    public SeaPearlSaladBlockTileRenderer() {
        super((GeoModel)new SeaPearlSaladBlockBlockModel());
    }

    public RenderType getRenderType(SeaPearlSaladBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

