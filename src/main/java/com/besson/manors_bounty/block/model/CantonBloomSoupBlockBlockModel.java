package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.CantonBloomSoupBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CantonBloomSoupBlockBlockModel
extends GeoModel<CantonBloomSoupBlockTileEntity> {
    public ResourceLocation getAnimationResource(CantonBloomSoupBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/canton_bloom_soup.animation.json");
    }

    public ResourceLocation getModelResource(CantonBloomSoupBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/canton_bloom_soup.geo.json");
    }

    public ResourceLocation getTextureResource(CantonBloomSoupBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/canton_bloom_soup.png");
    }
}

