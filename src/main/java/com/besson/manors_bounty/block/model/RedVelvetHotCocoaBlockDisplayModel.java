package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.RedVelvetHotCocoaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RedVelvetHotCocoaBlockDisplayModel
extends GeoModel<RedVelvetHotCocoaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(RedVelvetHotCocoaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/red_velvet_hot_cocoa.animation.json");
    }

    public ResourceLocation getModelResource(RedVelvetHotCocoaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/red_velvet_hot_cocoa.geo.json");
    }

    public ResourceLocation getTextureResource(RedVelvetHotCocoaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/red_velvet_hot_cocoa_block.png");
    }
}

