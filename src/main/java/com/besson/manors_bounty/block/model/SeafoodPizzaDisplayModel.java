package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.SeafoodPizzaDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SeafoodPizzaDisplayModel
extends GeoModel<SeafoodPizzaDisplayItem> {
    public ResourceLocation getAnimationResource(SeafoodPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/seafood_pizza.animation.json");
    }

    public ResourceLocation getModelResource(SeafoodPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/seafood_pizza.geo.json");
    }

    public ResourceLocation getTextureResource(SeafoodPizzaDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/seafood_pizza_block.png");
    }
}

