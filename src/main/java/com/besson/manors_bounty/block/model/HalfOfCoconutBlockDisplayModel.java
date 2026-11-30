package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.HalfOfCoconutBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class HalfOfCoconutBlockDisplayModel
extends GeoModel<HalfOfCoconutBlockDisplayItem> {
    public ResourceLocation getAnimationResource(HalfOfCoconutBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/half_of_coconut.animation.json");
    }

    public ResourceLocation getModelResource(HalfOfCoconutBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/half_of_coconut.geo.json");
    }

    public ResourceLocation getTextureResource(HalfOfCoconutBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/half_of_coconut_block.png");
    }
}

