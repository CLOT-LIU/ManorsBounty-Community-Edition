package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.HawaiianPizzaDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class HawaiianPizzaDisplayModel
extends GeoModel<HawaiianPizzaDisplayItem> {
    public ResourceLocation getAnimationResource(HawaiianPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/hawaiian_pizza.animation.json");
    }

    public ResourceLocation getModelResource(HawaiianPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/hawaiian_pizza.geo.json");
    }

    public ResourceLocation getTextureResource(HawaiianPizzaDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/hawaiian_pizza_block.png");
    }
}

