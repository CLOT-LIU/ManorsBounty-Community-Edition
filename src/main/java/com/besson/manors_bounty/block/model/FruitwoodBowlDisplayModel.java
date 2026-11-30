package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.FruitwoodBowlDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FruitwoodBowlDisplayModel
extends GeoModel<FruitwoodBowlDisplayItem> {
    public ResourceLocation getAnimationResource(FruitwoodBowlDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/fruitwood_bowl.animation.json");
    }

    public ResourceLocation getModelResource(FruitwoodBowlDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/fruitwood_bowl.geo.json");
    }

    public ResourceLocation getTextureResource(FruitwoodBowlDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/fruitwood_bowl_block.png");
    }
}

