package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.PepperoniPizzaDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PepperoniPizzaDisplayModel
extends GeoModel<PepperoniPizzaDisplayItem> {
    public ResourceLocation getAnimationResource(PepperoniPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pepperoni_pizza.animation.json");
    }

    public ResourceLocation getModelResource(PepperoniPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pepperoni_pizza.geo.json");
    }

    public ResourceLocation getTextureResource(PepperoniPizzaDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pepperoni_pizza_block.png");
    }
}

