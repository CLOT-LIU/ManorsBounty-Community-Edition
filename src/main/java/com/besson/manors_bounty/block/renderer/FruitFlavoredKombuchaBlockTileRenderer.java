package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.FruitFlavoredKombuchaBlockTileEntity;
import com.besson.manors_bounty.block.model.FruitFlavoredKombuchaBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class FruitFlavoredKombuchaBlockTileRenderer
extends GeoBlockRenderer<FruitFlavoredKombuchaBlockTileEntity> {
    public FruitFlavoredKombuchaBlockTileRenderer() {
        super((GeoModel)new FruitFlavoredKombuchaBlockBlockModel());
    }

    public RenderType getRenderType(FruitFlavoredKombuchaBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

