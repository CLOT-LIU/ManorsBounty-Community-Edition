package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.MelonSaladBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MelonSaladBlockDisplayModel
extends GeoModel<MelonSaladBlockDisplayItem> {
    public ResourceLocation getAnimationResource(MelonSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/melon_salad.animation.json");
    }

    public ResourceLocation getModelResource(MelonSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/melon_salad.geo.json");
    }

    public ResourceLocation getTextureResource(MelonSaladBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/melon_salad_block.png");
    }
}

