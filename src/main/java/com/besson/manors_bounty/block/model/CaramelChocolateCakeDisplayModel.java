package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.CaramelChocolateCakeDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CaramelChocolateCakeDisplayModel
extends GeoModel<CaramelChocolateCakeDisplayItem> {
    public ResourceLocation getAnimationResource(CaramelChocolateCakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/caramel_chocolate_cake.animation.json");
    }

    public ResourceLocation getModelResource(CaramelChocolateCakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/caramel_chocolate_cake.geo.json");
    }

    public ResourceLocation getTextureResource(CaramelChocolateCakeDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/caramel_chocolate_cake.png");
    }
}

