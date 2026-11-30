package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.RussianTeaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RussianTeaBlockDisplayModel
extends GeoModel<RussianTeaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(RussianTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/russian_tea.animation.json");
    }

    public ResourceLocation getModelResource(RussianTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/russian_tea.geo.json");
    }

    public ResourceLocation getTextureResource(RussianTeaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/russian_tea_block.png");
    }
}

