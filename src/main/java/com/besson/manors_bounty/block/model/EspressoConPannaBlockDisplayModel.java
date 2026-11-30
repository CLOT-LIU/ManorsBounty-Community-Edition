package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.EspressoConPannaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EspressoConPannaBlockDisplayModel
extends GeoModel<EspressoConPannaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(EspressoConPannaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/espresso_con_panna.animation.json");
    }

    public ResourceLocation getModelResource(EspressoConPannaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/espresso_con_panna.geo.json");
    }

    public ResourceLocation getTextureResource(EspressoConPannaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/espresso_con_panna_block.png");
    }
}

