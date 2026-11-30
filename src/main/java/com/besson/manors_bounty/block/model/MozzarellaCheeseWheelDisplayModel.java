package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.MozzarellaCheeseWheelDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MozzarellaCheeseWheelDisplayModel
extends GeoModel<MozzarellaCheeseWheelDisplayItem> {
    public ResourceLocation getAnimationResource(MozzarellaCheeseWheelDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheese_wheel.animation.json");
    }

    public ResourceLocation getModelResource(MozzarellaCheeseWheelDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheese_wheel.geo.json");
    }

    public ResourceLocation getTextureResource(MozzarellaCheeseWheelDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/mozzarella_cheese_wheel_block.png");
    }
}

