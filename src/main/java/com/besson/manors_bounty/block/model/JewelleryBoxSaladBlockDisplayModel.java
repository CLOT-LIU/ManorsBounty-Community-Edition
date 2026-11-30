package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.JewelleryBoxSaladBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class JewelleryBoxSaladBlockDisplayModel
extends GeoModel<JewelleryBoxSaladBlockDisplayItem> {
    public ResourceLocation getAnimationResource(JewelleryBoxSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/jewellery_box_salad.animation.json");
    }

    public ResourceLocation getModelResource(JewelleryBoxSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/jewellery_box_salad.geo.json");
    }

    public ResourceLocation getTextureResource(JewelleryBoxSaladBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/jewellery_box_salad.png");
    }
}

