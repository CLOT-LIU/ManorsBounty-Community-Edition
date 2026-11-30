package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.MagicCircleCarpetDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MagicCircleCarpetDisplayModel
extends GeoModel<MagicCircleCarpetDisplayItem> {
    public ResourceLocation getAnimationResource(MagicCircleCarpetDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/magic_circle_carpet_down.animation.json");
    }

    public ResourceLocation getModelResource(MagicCircleCarpetDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/magic_circle_carpet_down.geo.json");
    }

    public ResourceLocation getTextureResource(MagicCircleCarpetDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/magic_circle_carpet.png");
    }
}

