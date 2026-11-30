package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.BlackTeaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BlackTeaBlockDisplayModel
extends GeoModel<BlackTeaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(BlackTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/black_tea.animation.json");
    }

    public ResourceLocation getModelResource(BlackTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/black_tea.geo.json");
    }

    public ResourceLocation getTextureResource(BlackTeaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/black_tea_block.png");
    }
}

