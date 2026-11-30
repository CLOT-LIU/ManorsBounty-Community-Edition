package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.PicnicMatDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PicnicMatDisplayModel
extends GeoModel<PicnicMatDisplayItem> {
    public ResourceLocation getAnimationResource(PicnicMatDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/magic_circle_carpet_down.animation.json");
    }

    public ResourceLocation getModelResource(PicnicMatDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/magic_circle_carpet_down.geo.json");
    }

    public ResourceLocation getTextureResource(PicnicMatDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/picnic_mat.png");
    }
}

