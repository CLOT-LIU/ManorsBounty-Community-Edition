package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.NetherWartSoulCakeTileEntity;
import com.besson.manors_bounty.block.model.NetherWartSoulCakeBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class NetherWartSoulCakeTileRenderer
extends GeoBlockRenderer<NetherWartSoulCakeTileEntity> {
    public NetherWartSoulCakeTileRenderer() {
        super((GeoModel)new NetherWartSoulCakeBlockModel());
    }

    public RenderType getRenderType(NetherWartSoulCakeTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

