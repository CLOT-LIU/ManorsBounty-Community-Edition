package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.GreenTeaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GreenTeaBlockDisplayModel
extends GeoModel<GreenTeaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(GreenTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/green_tea.animation.json");
    }

    public ResourceLocation getModelResource(GreenTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/green_tea.geo.json");
    }

    public ResourceLocation getTextureResource(GreenTeaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/green_tea_block.png");
    }
}

