package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.TrufflePieDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class TrufflePieDisplayModel
extends GeoModel<TrufflePieDisplayItem> {
    public ResourceLocation getAnimationResource(TrufflePieDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/big_pie_slice.animation.json");
    }

    public ResourceLocation getModelResource(TrufflePieDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/big_pie_slice.geo.json");
    }

    public ResourceLocation getTextureResource(TrufflePieDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/truffle_pie.png");
    }
}

