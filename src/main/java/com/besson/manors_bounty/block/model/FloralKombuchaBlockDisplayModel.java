package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.FloralKombuchaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FloralKombuchaBlockDisplayModel
extends GeoModel<FloralKombuchaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(FloralKombuchaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/floral_kombucha.animation.json");
    }

    public ResourceLocation getModelResource(FloralKombuchaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/floral_kombucha.geo.json");
    }

    public ResourceLocation getTextureResource(FloralKombuchaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/floral_kombucha_block.png");
    }
}

