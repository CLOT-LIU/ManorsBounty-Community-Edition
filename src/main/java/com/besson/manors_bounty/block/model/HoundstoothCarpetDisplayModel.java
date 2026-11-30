package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.HoundstoothCarpetDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class HoundstoothCarpetDisplayModel
extends GeoModel<HoundstoothCarpetDisplayItem> {
    public ResourceLocation getAnimationResource(HoundstoothCarpetDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/houndstooth_carpet_down.animation.json");
    }

    public ResourceLocation getModelResource(HoundstoothCarpetDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/houndstooth_carpet_down.geo.json");
    }

    public ResourceLocation getTextureResource(HoundstoothCarpetDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/houndstooth_carpet.png");
    }
}

