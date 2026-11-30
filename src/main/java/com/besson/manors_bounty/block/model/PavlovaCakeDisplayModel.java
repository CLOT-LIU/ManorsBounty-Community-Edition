package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.PavlovaCakeDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PavlovaCakeDisplayModel
extends GeoModel<PavlovaCakeDisplayItem> {
    public ResourceLocation getAnimationResource(PavlovaCakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pavlova_cake.animation.json");
    }

    public ResourceLocation getModelResource(PavlovaCakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pavlova_cake.geo.json");
    }

    public ResourceLocation getTextureResource(PavlovaCakeDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pavlova_cake.png");
    }
}

