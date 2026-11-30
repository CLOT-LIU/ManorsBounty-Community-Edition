package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.StrawberryShortcakeDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class StrawberryShortcakeDisplayModel
extends GeoModel<StrawberryShortcakeDisplayItem> {
    public ResourceLocation getAnimationResource(StrawberryShortcakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/strawberry_shortcake.animation.json");
    }

    public ResourceLocation getModelResource(StrawberryShortcakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/strawberry_shortcake.geo.json");
    }

    public ResourceLocation getTextureResource(StrawberryShortcakeDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/strawberry_shortcake.png");
    }
}

