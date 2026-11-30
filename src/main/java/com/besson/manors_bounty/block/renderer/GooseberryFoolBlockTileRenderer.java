package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.GooseberryFoolBlockTileEntity;
import com.besson.manors_bounty.block.model.GooseberryFoolBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class GooseberryFoolBlockTileRenderer
extends GeoBlockRenderer<GooseberryFoolBlockTileEntity> {
    public GooseberryFoolBlockTileRenderer() {
        super((GeoModel)new GooseberryFoolBlockBlockModel());
    }

    public RenderType getRenderType(GooseberryFoolBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

