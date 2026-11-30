package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.KombuchaBlockTileEntity;
import com.besson.manors_bounty.block.model.KombuchaBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class KombuchaBlockTileRenderer
extends GeoBlockRenderer<KombuchaBlockTileEntity> {
    public KombuchaBlockTileRenderer() {
        super((GeoModel)new KombuchaBlockBlockModel());
    }

    public RenderType getRenderType(KombuchaBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

