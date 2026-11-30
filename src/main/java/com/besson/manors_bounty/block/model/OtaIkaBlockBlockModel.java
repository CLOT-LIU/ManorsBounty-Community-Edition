package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.OtaIkaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class OtaIkaBlockBlockModel
extends GeoModel<OtaIkaBlockTileEntity> {
    public ResourceLocation getAnimationResource(OtaIkaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/ota_ika.animation.json");
    }

    public ResourceLocation getModelResource(OtaIkaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/ota_ika.geo.json");
    }

    public ResourceLocation getTextureResource(OtaIkaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/ota_ika_block.png");
    }
}

