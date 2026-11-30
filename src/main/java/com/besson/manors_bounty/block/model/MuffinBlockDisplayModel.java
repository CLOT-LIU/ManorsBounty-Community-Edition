package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.MuffinBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MuffinBlockDisplayModel
extends GeoModel<MuffinBlockDisplayItem> {
    public ResourceLocation getAnimationResource(MuffinBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/muffin.animation.json");
    }

    public ResourceLocation getModelResource(MuffinBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/muffin.geo.json");
    }

    public ResourceLocation getTextureResource(MuffinBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/muffin_block.png");
    }
}

