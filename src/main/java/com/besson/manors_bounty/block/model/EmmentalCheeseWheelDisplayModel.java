package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.EmmentalCheeseWheelDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EmmentalCheeseWheelDisplayModel
extends GeoModel<EmmentalCheeseWheelDisplayItem> {
    public ResourceLocation getAnimationResource(EmmentalCheeseWheelDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheese_wheel.animation.json");
    }

    public ResourceLocation getModelResource(EmmentalCheeseWheelDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheese_wheel.geo.json");
    }

    public ResourceLocation getTextureResource(EmmentalCheeseWheelDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/emmental_cheese_wheel_block.png");
    }
}

