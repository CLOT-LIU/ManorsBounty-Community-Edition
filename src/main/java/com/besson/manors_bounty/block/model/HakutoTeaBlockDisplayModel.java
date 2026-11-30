package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.HakutoTeaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class HakutoTeaBlockDisplayModel
extends GeoModel<HakutoTeaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(HakutoTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/hakuto_tea.animation.json");
    }

    public ResourceLocation getModelResource(HakutoTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/hakuto_tea.geo.json");
    }

    public ResourceLocation getTextureResource(HakutoTeaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/hakuto_tea_block.png");
    }
}

