package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.ShirazCarpetDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ShirazCarpetDisplayModel
extends GeoModel<ShirazCarpetDisplayItem> {
    public ResourceLocation getAnimationResource(ShirazCarpetDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/shiraz_carpet_down.animation.json");
    }

    public ResourceLocation getModelResource(ShirazCarpetDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/shiraz_carpet_down.geo.json");
    }

    public ResourceLocation getTextureResource(ShirazCarpetDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/shiraz_carpet.png");
    }
}

