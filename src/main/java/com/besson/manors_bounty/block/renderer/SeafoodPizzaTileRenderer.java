package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.SeafoodPizzaTileEntity;
import com.besson.manors_bounty.block.model.SeafoodPizzaBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class SeafoodPizzaTileRenderer
extends GeoBlockRenderer<SeafoodPizzaTileEntity> {
    public SeafoodPizzaTileRenderer() {
        super((GeoModel)new SeafoodPizzaBlockModel());
    }

    public RenderType getRenderType(SeafoodPizzaTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

