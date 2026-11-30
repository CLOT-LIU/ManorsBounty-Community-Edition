package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.PavlovaCakeTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PavlovaCakeBlockModel
extends GeoModel<PavlovaCakeTileEntity> {
    public ResourceLocation getAnimationResource(PavlovaCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pavlova_cake_1.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pavlova_cake_2.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pavlova_cake_3.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pavlova_cake.animation.json");
    }

    public ResourceLocation getModelResource(PavlovaCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pavlova_cake_1.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pavlova_cake_2.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pavlova_cake_3.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pavlova_cake.geo.json");
    }

    public ResourceLocation getTextureResource(PavlovaCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pavlova_cake.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pavlova_cake.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pavlova_cake.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pavlova_cake.png");
    }
}

