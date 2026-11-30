package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.BananaTreeBunchTileEntity;
import com.besson.manors_bounty.block.model.BananaTreeBunchBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class BananaTreeBunchTileRenderer
extends GeoBlockRenderer<BananaTreeBunchTileEntity> {
    public BananaTreeBunchTileRenderer() {
        super((GeoModel)new BananaTreeBunchBlockModel());
    }

    public RenderType getRenderType(BananaTreeBunchTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

