package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.VanillaPizzaDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class VanillaPizzaDisplayModel
extends GeoModel<VanillaPizzaDisplayItem> {
    public ResourceLocation getAnimationResource(VanillaPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/vanilla_pizza.animation.json");
    }

    public ResourceLocation getModelResource(VanillaPizzaDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/vanilla_pizza.geo.json");
    }

    public ResourceLocation getTextureResource(VanillaPizzaDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/vanilla_pizza_block.png");
    }
}

