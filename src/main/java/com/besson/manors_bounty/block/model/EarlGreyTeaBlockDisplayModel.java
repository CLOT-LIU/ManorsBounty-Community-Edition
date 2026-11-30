package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.EarlGreyTeaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EarlGreyTeaBlockDisplayModel
extends GeoModel<EarlGreyTeaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(EarlGreyTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/earl_grey_tea.animation.json");
    }

    public ResourceLocation getModelResource(EarlGreyTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/earl_grey_tea.geo.json");
    }

    public ResourceLocation getTextureResource(EarlGreyTeaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/earl_grey_tea_block.png");
    }
}

