package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.CitrusBavaroisBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CitrusBavaroisBlockBlockModel
extends GeoModel<CitrusBavaroisBlockTileEntity> {
    public ResourceLocation getAnimationResource(CitrusBavaroisBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/citrus_bavarois.animation.json");
    }

    public ResourceLocation getModelResource(CitrusBavaroisBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/citrus_bavarois.geo.json");
    }

    public ResourceLocation getTextureResource(CitrusBavaroisBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/citrus_bavarois_block.png");
    }
}

