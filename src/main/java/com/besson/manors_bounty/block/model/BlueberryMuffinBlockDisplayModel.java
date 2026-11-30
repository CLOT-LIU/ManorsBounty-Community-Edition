package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.BlueberryMuffinBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BlueberryMuffinBlockDisplayModel
extends GeoModel<BlueberryMuffinBlockDisplayItem> {
    public ResourceLocation getAnimationResource(BlueberryMuffinBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/muffin.animation.json");
    }

    public ResourceLocation getModelResource(BlueberryMuffinBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/muffin.geo.json");
    }

    public ResourceLocation getTextureResource(BlueberryMuffinBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/blueberry_muffin_block.png");
    }
}

