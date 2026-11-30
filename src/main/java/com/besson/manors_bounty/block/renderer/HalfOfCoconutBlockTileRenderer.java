package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.HalfOfCoconutBlockTileEntity;
import com.besson.manors_bounty.block.model.HalfOfCoconutBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class HalfOfCoconutBlockTileRenderer
extends GeoBlockRenderer<HalfOfCoconutBlockTileEntity> {
    public HalfOfCoconutBlockTileRenderer() {
        super((GeoModel)new HalfOfCoconutBlockBlockModel());
    }

    public RenderType getRenderType(HalfOfCoconutBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

