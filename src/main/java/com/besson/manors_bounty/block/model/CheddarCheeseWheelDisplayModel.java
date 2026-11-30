package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.CheddarCheeseWheelDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CheddarCheeseWheelDisplayModel
extends GeoModel<CheddarCheeseWheelDisplayItem> {
    public ResourceLocation getAnimationResource(CheddarCheeseWheelDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheese_wheel.animation.json");
    }

    public ResourceLocation getModelResource(CheddarCheeseWheelDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheese_wheel.geo.json");
    }

    public ResourceLocation getTextureResource(CheddarCheeseWheelDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cheddar_cheese_wheel_block.png");
    }
}

