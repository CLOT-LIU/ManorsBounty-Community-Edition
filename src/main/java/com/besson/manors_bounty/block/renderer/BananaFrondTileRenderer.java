package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.BananaFrondTileEntity;
import com.besson.manors_bounty.block.model.BananaFrondBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class BananaFrondTileRenderer
extends GeoBlockRenderer<BananaFrondTileEntity> {
    public BananaFrondTileRenderer() {
        super((GeoModel)new BananaFrondBlockModel());
    }

    public RenderType getRenderType(BananaFrondTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

