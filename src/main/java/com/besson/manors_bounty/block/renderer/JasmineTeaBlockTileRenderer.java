package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.JasmineTeaBlockTileEntity;
import com.besson.manors_bounty.block.model.JasmineTeaBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class JasmineTeaBlockTileRenderer
extends GeoBlockRenderer<JasmineTeaBlockTileEntity> {
    public JasmineTeaBlockTileRenderer() {
        super((GeoModel)new JasmineTeaBlockBlockModel());
    }

    public RenderType getRenderType(JasmineTeaBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

