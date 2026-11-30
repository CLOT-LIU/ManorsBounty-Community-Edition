package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.CitrusBavaroisBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CitrusBavaroisBlockDisplayModel
extends GeoModel<CitrusBavaroisBlockDisplayItem> {
    public ResourceLocation getAnimationResource(CitrusBavaroisBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/citrus_bavarois.animation.json");
    }

    public ResourceLocation getModelResource(CitrusBavaroisBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/citrus_bavarois.geo.json");
    }

    public ResourceLocation getTextureResource(CitrusBavaroisBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/citrus_bavarois_block.png");
    }
}

