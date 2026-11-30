package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.ShirazCarpetTileEntity;
import com.besson.manors_bounty.block.model.ShirazCarpetBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class ShirazCarpetTileRenderer
extends GeoBlockRenderer<ShirazCarpetTileEntity> {
    public ShirazCarpetTileRenderer() {
        super((GeoModel)new ShirazCarpetBlockModel());
    }

    public RenderType getRenderType(ShirazCarpetTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

