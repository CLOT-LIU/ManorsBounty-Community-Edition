package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.RussianTeaBlockTileEntity;
import com.besson.manors_bounty.block.model.RussianTeaBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class RussianTeaBlockTileRenderer
extends GeoBlockRenderer<RussianTeaBlockTileEntity> {
    public RussianTeaBlockTileRenderer() {
        super((GeoModel)new RussianTeaBlockBlockModel());
    }

    public RenderType getRenderType(RussianTeaBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

