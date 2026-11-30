package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.PuddingALaModeBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PuddingALaModeBlockDisplayModel
extends GeoModel<PuddingALaModeBlockDisplayItem> {
    public ResourceLocation getAnimationResource(PuddingALaModeBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pudding_a_la_mode.animation.json");
    }

    public ResourceLocation getModelResource(PuddingALaModeBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pudding_a_la_mode.geo.json");
    }

    public ResourceLocation getTextureResource(PuddingALaModeBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pudding_a_la_mode.png");
    }
}

