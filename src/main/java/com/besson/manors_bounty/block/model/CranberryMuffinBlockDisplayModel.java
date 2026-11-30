package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.CranberryMuffinBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CranberryMuffinBlockDisplayModel
extends GeoModel<CranberryMuffinBlockDisplayItem> {
    public ResourceLocation getAnimationResource(CranberryMuffinBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/muffin.animation.json");
    }

    public ResourceLocation getModelResource(CranberryMuffinBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/muffin.geo.json");
    }

    public ResourceLocation getTextureResource(CranberryMuffinBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cranberry_muffin_block.png");
    }
}

