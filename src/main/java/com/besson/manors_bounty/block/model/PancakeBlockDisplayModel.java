package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.PancakeBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PancakeBlockDisplayModel
extends GeoModel<PancakeBlockDisplayItem> {
    public ResourceLocation getAnimationResource(PancakeBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pancake.animation.json");
    }

    public ResourceLocation getModelResource(PancakeBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pancake.geo.json");
    }

    public ResourceLocation getTextureResource(PancakeBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pancake_block.png");
    }
}

