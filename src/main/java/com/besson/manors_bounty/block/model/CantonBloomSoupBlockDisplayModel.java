package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.CantonBloomSoupBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CantonBloomSoupBlockDisplayModel
extends GeoModel<CantonBloomSoupBlockDisplayItem> {
    public ResourceLocation getAnimationResource(CantonBloomSoupBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/canton_bloom_soup.animation.json");
    }

    public ResourceLocation getModelResource(CantonBloomSoupBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/canton_bloom_soup.geo.json");
    }

    public ResourceLocation getTextureResource(CantonBloomSoupBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/canton_bloom_soup.png");
    }
}

