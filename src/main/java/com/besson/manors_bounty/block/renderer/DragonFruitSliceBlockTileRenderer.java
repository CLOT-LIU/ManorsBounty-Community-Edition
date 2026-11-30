package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.DragonFruitSliceBlockTileEntity;
import com.besson.manors_bounty.block.model.DragonFruitSliceBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class DragonFruitSliceBlockTileRenderer
extends GeoBlockRenderer<DragonFruitSliceBlockTileEntity> {
    public DragonFruitSliceBlockTileRenderer() {
        super((GeoModel)new DragonFruitSliceBlockBlockModel());
    }

    public RenderType getRenderType(DragonFruitSliceBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

