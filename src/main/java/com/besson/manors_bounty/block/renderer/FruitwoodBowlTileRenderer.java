package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.FruitwoodBowlTileEntity;
import com.besson.manors_bounty.block.model.FruitwoodBowlBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class FruitwoodBowlTileRenderer
extends GeoBlockRenderer<FruitwoodBowlTileEntity> {
    public FruitwoodBowlTileRenderer() {
        super((GeoModel)new FruitwoodBowlBlockModel());
    }

    public RenderType getRenderType(FruitwoodBowlTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

