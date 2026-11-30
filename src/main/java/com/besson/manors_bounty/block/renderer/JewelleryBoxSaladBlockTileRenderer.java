package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.JewelleryBoxSaladBlockTileEntity;
import com.besson.manors_bounty.block.model.JewelleryBoxSaladBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class JewelleryBoxSaladBlockTileRenderer
extends GeoBlockRenderer<JewelleryBoxSaladBlockTileEntity> {
    public JewelleryBoxSaladBlockTileRenderer() {
        super((GeoModel)new JewelleryBoxSaladBlockBlockModel());
    }

    public RenderType getRenderType(JewelleryBoxSaladBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

