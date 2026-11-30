package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.HoundstoothInfiniteCarpetDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class HoundstoothInfiniteCarpetDisplayModel
extends GeoModel<HoundstoothInfiniteCarpetDisplayItem> {
    public ResourceLocation getAnimationResource(HoundstoothInfiniteCarpetDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/16x_normal_carpet.animation.json");
    }

    public ResourceLocation getModelResource(HoundstoothInfiniteCarpetDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/16x_normal_carpet.geo.json");
    }

    public ResourceLocation getTextureResource(HoundstoothInfiniteCarpetDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/houndstooth_infinite_carpet.png");
    }
}

