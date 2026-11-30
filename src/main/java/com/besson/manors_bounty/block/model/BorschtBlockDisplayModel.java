package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.BorschtBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BorschtBlockDisplayModel
extends GeoModel<BorschtBlockDisplayItem> {
    public ResourceLocation getAnimationResource(BorschtBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/borscht.animation.json");
    }

    public ResourceLocation getModelResource(BorschtBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/borscht.geo.json");
    }

    public ResourceLocation getTextureResource(BorschtBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/borscht_block.png");
    }
}

