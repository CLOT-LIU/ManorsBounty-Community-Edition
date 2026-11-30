package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.SeaPearlSaladBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SeaPearlSaladBlockDisplayModel
extends GeoModel<SeaPearlSaladBlockDisplayItem> {
    public ResourceLocation getAnimationResource(SeaPearlSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/sea_pearl_salad.animation.json");
    }

    public ResourceLocation getModelResource(SeaPearlSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/sea_pearl_salad.geo.json");
    }

    public ResourceLocation getTextureResource(SeaPearlSaladBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/sea_pearl_salad_block.png");
    }
}

