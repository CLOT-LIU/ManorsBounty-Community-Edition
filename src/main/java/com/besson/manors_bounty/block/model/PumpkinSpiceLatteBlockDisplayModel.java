package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.PumpkinSpiceLatteBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PumpkinSpiceLatteBlockDisplayModel
extends GeoModel<PumpkinSpiceLatteBlockDisplayItem> {
    public ResourceLocation getAnimationResource(PumpkinSpiceLatteBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pumpkin_spice_latte.animation.json");
    }

    public ResourceLocation getModelResource(PumpkinSpiceLatteBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pumpkin_spice_latte.geo.json");
    }

    public ResourceLocation getTextureResource(PumpkinSpiceLatteBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pumpkin_spice_latte_block.png");
    }
}

