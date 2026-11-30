package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.DurianPizzaDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DurianPizzaDisplayModel
extends GeoModel<DurianPizzaDisplayItem> {
    public ResourceLocation getAnimationResource(DurianPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/durian_pizza.animation.json");
    }

    public ResourceLocation getModelResource(DurianPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/durian_pizza.geo.json");
    }

    public ResourceLocation getTextureResource(DurianPizzaDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/durian_pizza_block.png");
    }
}

