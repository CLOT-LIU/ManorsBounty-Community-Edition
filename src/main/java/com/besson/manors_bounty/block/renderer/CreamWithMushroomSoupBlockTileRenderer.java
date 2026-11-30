package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.CreamWithMushroomSoupBlockTileEntity;
import com.besson.manors_bounty.block.model.CreamWithMushroomSoupBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CreamWithMushroomSoupBlockTileRenderer
extends GeoBlockRenderer<CreamWithMushroomSoupBlockTileEntity> {
    public CreamWithMushroomSoupBlockTileRenderer() {
        super((GeoModel)new CreamWithMushroomSoupBlockBlockModel());
    }

    public RenderType getRenderType(CreamWithMushroomSoupBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

