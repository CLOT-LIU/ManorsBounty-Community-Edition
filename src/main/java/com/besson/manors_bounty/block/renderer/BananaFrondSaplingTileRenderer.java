package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.BananaFrondSaplingTileEntity;
import com.besson.manors_bounty.block.model.BananaFrondSaplingBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class BananaFrondSaplingTileRenderer
extends GeoBlockRenderer<BananaFrondSaplingTileEntity> {
    public BananaFrondSaplingTileRenderer() {
        super((GeoModel)new BananaFrondSaplingBlockModel());
    }

    public RenderType getRenderType(BananaFrondSaplingTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

