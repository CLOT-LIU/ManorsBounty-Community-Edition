package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.CherriesPieDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CherriesPieDisplayModel
extends GeoModel<CherriesPieDisplayItem> {
    public ResourceLocation getAnimationResource(CherriesPieDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/big_pie_slice.animation.json");
    }

    public ResourceLocation getModelResource(CherriesPieDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/big_pie_slice.geo.json");
    }

    public ResourceLocation getTextureResource(CherriesPieDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cherries_pie.png");
    }
}

