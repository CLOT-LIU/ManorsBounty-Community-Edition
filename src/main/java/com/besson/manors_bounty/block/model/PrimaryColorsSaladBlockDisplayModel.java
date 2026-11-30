package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.PrimaryColorsSaladBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PrimaryColorsSaladBlockDisplayModel
extends GeoModel<PrimaryColorsSaladBlockDisplayItem> {
    public ResourceLocation getAnimationResource(PrimaryColorsSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/primary_colors_salad.animation.json");
    }

    public ResourceLocation getModelResource(PrimaryColorsSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/primary_colors_salad.geo.json");
    }

    public ResourceLocation getTextureResource(PrimaryColorsSaladBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/primary_colors_salad_block.png");
    }
}

