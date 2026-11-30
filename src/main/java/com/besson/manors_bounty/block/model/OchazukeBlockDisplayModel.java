package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.OchazukeBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class OchazukeBlockDisplayModel
extends GeoModel<OchazukeBlockDisplayItem> {
    public ResourceLocation getAnimationResource(OchazukeBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/ochazuke.animation.json");
    }

    public ResourceLocation getModelResource(OchazukeBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/ochazuke.geo.json");
    }

    public ResourceLocation getTextureResource(OchazukeBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/ochazuke_block.png");
    }
}

