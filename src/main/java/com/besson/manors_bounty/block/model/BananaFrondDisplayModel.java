package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.BananaFrondDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BananaFrondDisplayModel
extends GeoModel<BananaFrondDisplayItem> {
    public ResourceLocation getAnimationResource(BananaFrondDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_frond_down.animation.json");
    }

    public ResourceLocation getModelResource(BananaFrondDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_frond_down.geo.json");
    }

    public ResourceLocation getTextureResource(BananaFrondDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_frond.png");
    }
}

