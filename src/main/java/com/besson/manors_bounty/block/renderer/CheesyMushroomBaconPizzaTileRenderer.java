package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.CheesyMushroomBaconPizzaTileEntity;
import com.besson.manors_bounty.block.model.CheesyMushroomBaconPizzaBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CheesyMushroomBaconPizzaTileRenderer
extends GeoBlockRenderer<CheesyMushroomBaconPizzaTileEntity> {
    public CheesyMushroomBaconPizzaTileRenderer() {
        super((GeoModel)new CheesyMushroomBaconPizzaBlockModel());
    }

    public RenderType getRenderType(CheesyMushroomBaconPizzaTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

