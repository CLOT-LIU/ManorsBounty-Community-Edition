package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.MisoSoupBlockTileEntity;
import com.besson.manors_bounty.block.model.MisoSoupBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class MisoSoupBlockTileRenderer
extends GeoBlockRenderer<MisoSoupBlockTileEntity> {
    public MisoSoupBlockTileRenderer() {
        super((GeoModel)new MisoSoupBlockBlockModel());
    }

    public RenderType getRenderType(MisoSoupBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

