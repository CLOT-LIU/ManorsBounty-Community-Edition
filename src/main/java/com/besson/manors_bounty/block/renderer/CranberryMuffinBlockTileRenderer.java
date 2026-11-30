package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.CranberryMuffinBlockTileEntity;
import com.besson.manors_bounty.block.model.CranberryMuffinBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CranberryMuffinBlockTileRenderer
extends GeoBlockRenderer<CranberryMuffinBlockTileEntity> {
    public CranberryMuffinBlockTileRenderer() {
        super((GeoModel)new CranberryMuffinBlockBlockModel());
    }

    public RenderType getRenderType(CranberryMuffinBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

