package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.GoofyGooberSundaeBlockTileEntity;
import com.besson.manors_bounty.block.model.GoofyGooberSundaeBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class GoofyGooberSundaeBlockTileRenderer
extends GeoBlockRenderer<GoofyGooberSundaeBlockTileEntity> {
    public GoofyGooberSundaeBlockTileRenderer() {
        super((GeoModel)new GoofyGooberSundaeBlockBlockModel());
    }

    public RenderType getRenderType(GoofyGooberSundaeBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

