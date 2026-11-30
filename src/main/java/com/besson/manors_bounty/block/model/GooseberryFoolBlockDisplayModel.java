package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.GooseberryFoolBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GooseberryFoolBlockDisplayModel
extends GeoModel<GooseberryFoolBlockDisplayItem> {
    public ResourceLocation getAnimationResource(GooseberryFoolBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/gooseberry_fool.animation.json");
    }

    public ResourceLocation getModelResource(GooseberryFoolBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/gooseberry_fool.geo.json");
    }

    public ResourceLocation getTextureResource(GooseberryFoolBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/gooseberry_fool_block.png");
    }
}

