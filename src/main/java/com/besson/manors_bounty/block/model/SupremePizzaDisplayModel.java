package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.SupremePizzaDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SupremePizzaDisplayModel
extends GeoModel<SupremePizzaDisplayItem> {
    public ResourceLocation getAnimationResource(SupremePizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/supreme_pizza.animation.json");
    }

    public ResourceLocation getModelResource(SupremePizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/supreme_pizza.geo.json");
    }

    public ResourceLocation getTextureResource(SupremePizzaDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/supreme_pizza_block.png");
    }
}

