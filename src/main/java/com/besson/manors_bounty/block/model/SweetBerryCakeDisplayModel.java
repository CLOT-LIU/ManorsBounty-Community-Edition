package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.SweetBerryCakeDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SweetBerryCakeDisplayModel
extends GeoModel<SweetBerryCakeDisplayItem> {
    public ResourceLocation getAnimationResource(SweetBerryCakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/sweet_berry_cake.animation.json");
    }

    public ResourceLocation getModelResource(SweetBerryCakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/sweet_berry_cake.geo.json");
    }

    public ResourceLocation getTextureResource(SweetBerryCakeDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/sweet_berry_cake.png");
    }
}

