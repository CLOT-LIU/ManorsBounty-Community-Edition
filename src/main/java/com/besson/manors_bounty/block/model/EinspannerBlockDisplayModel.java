package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.EinspannerBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EinspannerBlockDisplayModel
extends GeoModel<EinspannerBlockDisplayItem> {
    public ResourceLocation getAnimationResource(EinspannerBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/einspanner.animation.json");
    }

    public ResourceLocation getModelResource(EinspannerBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/einspanner.geo.json");
    }

    public ResourceLocation getTextureResource(EinspannerBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/einspanner_block.png");
    }
}

