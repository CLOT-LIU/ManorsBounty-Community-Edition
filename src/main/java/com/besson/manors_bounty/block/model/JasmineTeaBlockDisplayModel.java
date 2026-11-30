package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.JasmineTeaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class JasmineTeaBlockDisplayModel
extends GeoModel<JasmineTeaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(JasmineTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/jasmine_tea.animation.json");
    }

    public ResourceLocation getModelResource(JasmineTeaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/jasmine_tea.geo.json");
    }

    public ResourceLocation getTextureResource(JasmineTeaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/jasmine_tea_block.png");
    }
}

