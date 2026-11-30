package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.SuanmeitangBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SuanmeitangBlockDisplayModel
extends GeoModel<SuanmeitangBlockDisplayItem> {
    public ResourceLocation getAnimationResource(SuanmeitangBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/suanmeitang.animation.json");
    }

    public ResourceLocation getModelResource(SuanmeitangBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/suanmeitang.geo.json");
    }

    public ResourceLocation getTextureResource(SuanmeitangBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/suanmeitang_block.png");
    }
}

