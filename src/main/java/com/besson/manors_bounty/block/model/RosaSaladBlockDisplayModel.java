package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.RosaSaladBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RosaSaladBlockDisplayModel
extends GeoModel<RosaSaladBlockDisplayItem> {
    public ResourceLocation getAnimationResource(RosaSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/rosa_salad.animation.json");
    }

    public ResourceLocation getModelResource(RosaSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/rosa_salad.geo.json");
    }

    public ResourceLocation getTextureResource(RosaSaladBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/rosa_salad_block.png");
    }
}

