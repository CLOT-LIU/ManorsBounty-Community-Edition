package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.CornflakesBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CornflakesBlockDisplayModel
extends GeoModel<CornflakesBlockDisplayItem> {
    public ResourceLocation getAnimationResource(CornflakesBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cornflakes.animation.json");
    }

    public ResourceLocation getModelResource(CornflakesBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cornflakes.geo.json");
    }

    public ResourceLocation getTextureResource(CornflakesBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cornflakes_block.png");
    }
}

