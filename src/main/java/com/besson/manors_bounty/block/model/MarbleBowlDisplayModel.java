package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.MarbleBowlDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MarbleBowlDisplayModel
extends GeoModel<MarbleBowlDisplayItem> {
    public ResourceLocation getAnimationResource(MarbleBowlDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/marble_bowl.animation.json");
    }

    public ResourceLocation getModelResource(MarbleBowlDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/marble_bowl.geo.json");
    }

    public ResourceLocation getTextureResource(MarbleBowlDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/marble_bowl.png");
    }
}

