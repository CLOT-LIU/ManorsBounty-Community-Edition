package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.CosmicDragonSaladBlockTileEntity;
import com.besson.manors_bounty.block.model.CosmicDragonSaladBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CosmicDragonSaladBlockTileRenderer
extends GeoBlockRenderer<CosmicDragonSaladBlockTileEntity> {
    public CosmicDragonSaladBlockTileRenderer() {
        super((GeoModel)new CosmicDragonSaladBlockBlockModel());
    }

    public RenderType getRenderType(CosmicDragonSaladBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

