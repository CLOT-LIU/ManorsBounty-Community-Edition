package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.PumpkinSpiceLatteBlockTileEntity;
import com.besson.manors_bounty.block.model.PumpkinSpiceLatteBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class PumpkinSpiceLatteBlockTileRenderer
extends GeoBlockRenderer<PumpkinSpiceLatteBlockTileEntity> {
    public PumpkinSpiceLatteBlockTileRenderer() {
        super((GeoModel)new PumpkinSpiceLatteBlockBlockModel());
    }

    public RenderType getRenderType(PumpkinSpiceLatteBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

