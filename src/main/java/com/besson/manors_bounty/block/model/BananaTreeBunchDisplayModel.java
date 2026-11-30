package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.BananaTreeBunchDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BananaTreeBunchDisplayModel
extends GeoModel<BananaTreeBunchDisplayItem> {
    public ResourceLocation getAnimationResource(BananaTreeBunchDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_bunch_1.animation.json");
    }

    public ResourceLocation getModelResource(BananaTreeBunchDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_bunch_1.geo.json");
    }

    public ResourceLocation getTextureResource(BananaTreeBunchDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_bunch_1.png");
    }
}

