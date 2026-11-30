package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.SaffronTeaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SaffronTeaBlockDisplayModel
extends GeoModel<SaffronTeaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(SaffronTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/saffron_tea.animation.json");
    }

    public ResourceLocation getModelResource(SaffronTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/saffron_tea.geo.json");
    }

    public ResourceLocation getTextureResource(SaffronTeaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/saffron_tea_block.png");
    }
}

