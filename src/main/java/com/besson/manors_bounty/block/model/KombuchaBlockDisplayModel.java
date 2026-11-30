package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.KombuchaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class KombuchaBlockDisplayModel
extends GeoModel<KombuchaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(KombuchaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/kombucha.animation.json");
    }

    public ResourceLocation getModelResource(KombuchaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/kombucha.geo.json");
    }

    public ResourceLocation getTextureResource(KombuchaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/kombucha_block.png");
    }
}

