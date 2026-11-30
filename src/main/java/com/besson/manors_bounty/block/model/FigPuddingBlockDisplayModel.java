package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.FigPuddingBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FigPuddingBlockDisplayModel
extends GeoModel<FigPuddingBlockDisplayItem> {
    public ResourceLocation getAnimationResource(FigPuddingBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/fig_pudding.animation.json");
    }

    public ResourceLocation getModelResource(FigPuddingBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/fig_pudding.geo.json");
    }

    public ResourceLocation getTextureResource(FigPuddingBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/fig_pudding_block.png");
    }
}

