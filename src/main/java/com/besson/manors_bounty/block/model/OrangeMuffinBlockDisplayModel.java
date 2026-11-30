package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.OrangeMuffinBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class OrangeMuffinBlockDisplayModel
extends GeoModel<OrangeMuffinBlockDisplayItem> {
    public ResourceLocation getAnimationResource(OrangeMuffinBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/muffin.animation.json");
    }

    public ResourceLocation getModelResource(OrangeMuffinBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/muffin.geo.json");
    }

    public ResourceLocation getTextureResource(OrangeMuffinBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/orange_muffin_block.png");
    }
}

