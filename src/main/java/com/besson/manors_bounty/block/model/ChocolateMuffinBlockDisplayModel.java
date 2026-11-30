package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.ChocolateMuffinBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ChocolateMuffinBlockDisplayModel
extends GeoModel<ChocolateMuffinBlockDisplayItem> {
    public ResourceLocation getAnimationResource(ChocolateMuffinBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/muffin.animation.json");
    }

    public ResourceLocation getModelResource(ChocolateMuffinBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/muffin.geo.json");
    }

    public ResourceLocation getTextureResource(ChocolateMuffinBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/chocolate_muffin_block.png");
    }
}

