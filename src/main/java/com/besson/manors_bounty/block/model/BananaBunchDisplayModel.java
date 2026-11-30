package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.BananaBunchDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BananaBunchDisplayModel
extends GeoModel<BananaBunchDisplayItem> {
    public ResourceLocation getAnimationResource(BananaBunchDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_bunch.animation.json");
    }

    public ResourceLocation getModelResource(BananaBunchDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_bunch.geo.json");
    }

    public ResourceLocation getTextureResource(BananaBunchDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_bunch.png");
    }
}

