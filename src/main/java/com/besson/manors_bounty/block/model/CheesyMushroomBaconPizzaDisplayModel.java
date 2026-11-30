package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.CheesyMushroomBaconPizzaDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CheesyMushroomBaconPizzaDisplayModel
extends GeoModel<CheesyMushroomBaconPizzaDisplayItem> {
    public ResourceLocation getAnimationResource(CheesyMushroomBaconPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheesy_mushroom_bacon_pizza.animation.json");
    }

    public ResourceLocation getModelResource(CheesyMushroomBaconPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheesy_mushroom_bacon_pizza.geo.json");
    }

    public ResourceLocation getTextureResource(CheesyMushroomBaconPizzaDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cheesy_mushroom_bacon_pizza_block.png");
    }
}

