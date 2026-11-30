package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.FruitFlavoredKombuchaBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FruitFlavoredKombuchaBlockDisplayModel
extends GeoModel<FruitFlavoredKombuchaBlockDisplayItem> {
    public ResourceLocation getAnimationResource(FruitFlavoredKombuchaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/fruit_flavored_kombucha.animation.json");
    }

    public ResourceLocation getModelResource(FruitFlavoredKombuchaBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/fruit_flavored_kombucha.geo.json");
    }

    public ResourceLocation getTextureResource(FruitFlavoredKombuchaBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/fruit_flavored_kombucha_block.png");
    }
}

