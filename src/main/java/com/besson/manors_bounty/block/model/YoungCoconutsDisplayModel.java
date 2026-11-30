package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.YoungCoconutsDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class YoungCoconutsDisplayModel
extends GeoModel<YoungCoconutsDisplayItem> {
    public ResourceLocation getAnimationResource(YoungCoconutsDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/young_coconut_1.animation.json");
    }

    public ResourceLocation getModelResource(YoungCoconutsDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/young_coconut_1.geo.json");
    }

    public ResourceLocation getTextureResource(YoungCoconutsDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/young_coconut_1.png");
    }
}

