package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.PicnicMatInfiniteDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PicnicMatInfiniteDisplayModel
extends GeoModel<PicnicMatInfiniteDisplayItem> {
    public ResourceLocation getAnimationResource(PicnicMatInfiniteDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/16x_normal_carpet.animation.json");
    }

    public ResourceLocation getModelResource(PicnicMatInfiniteDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/16x_normal_carpet.geo.json");
    }

    public ResourceLocation getTextureResource(PicnicMatInfiniteDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/picnic_mat_infinite.png");
    }
}

