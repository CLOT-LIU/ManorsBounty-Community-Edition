package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.OtaIkaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class OtaIkaBlockDisplayModel
extends GeoModel<OtaIkaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(OtaIkaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/ota_ika.animation.json");
    }

    public ResourceLocation getModelResource(OtaIkaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/ota_ika.geo.json");
    }

    public ResourceLocation getTextureResource(OtaIkaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/ota_ika_block.png");
    }
}

