package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.CheesyMushroomBaconPizzaTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CheesyMushroomBaconPizzaBlockModel
extends GeoModel<CheesyMushroomBaconPizzaTileEntity> {
    public ResourceLocation getAnimationResource(CheesyMushroomBaconPizzaTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheesy_mushroom_bacon_pizza_1.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheesy_mushroom_bacon_pizza_2.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheesy_mushroom_bacon_pizza_3.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheesy_mushroom_bacon_pizza.animation.json");
    }

    public ResourceLocation getModelResource(CheesyMushroomBaconPizzaTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheesy_mushroom_bacon_pizza_1.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheesy_mushroom_bacon_pizza_2.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheesy_mushroom_bacon_pizza_3.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheesy_mushroom_bacon_pizza.geo.json");
    }

    public ResourceLocation getTextureResource(CheesyMushroomBaconPizzaTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cheesy_mushroom_bacon_pizza_block.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cheesy_mushroom_bacon_pizza_block.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cheesy_mushroom_bacon_pizza_block.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cheesy_mushroom_bacon_pizza_block.png");
    }
}

