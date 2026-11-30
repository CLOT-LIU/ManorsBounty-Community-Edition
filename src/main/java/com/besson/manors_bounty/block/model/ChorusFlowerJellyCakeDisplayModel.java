package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.ChorusFlowerJellyCakeDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ChorusFlowerJellyCakeDisplayModel
extends GeoModel<ChorusFlowerJellyCakeDisplayItem> {
    public ResourceLocation getAnimationResource(ChorusFlowerJellyCakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/chorus_flower_jelly_cake.animation.json");
    }

    public ResourceLocation getModelResource(ChorusFlowerJellyCakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/chorus_flower_jelly_cake.geo.json");
    }

    public ResourceLocation getTextureResource(ChorusFlowerJellyCakeDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/chorus_flower_jelly_cake.png");
    }
}

