package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.EmmentalCheeseWheelTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EmmentalCheeseWheelBlockModel
extends GeoModel<EmmentalCheeseWheelTileEntity> {
    public ResourceLocation getAnimationResource(EmmentalCheeseWheelTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheese_wheel_1cut.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheese_wheel_2cut.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheese_wheel_3cut.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cheese_wheel.animation.json");
    }

    public ResourceLocation getModelResource(EmmentalCheeseWheelTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheese_wheel_1cut.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheese_wheel_2cut.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheese_wheel_3cut.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cheese_wheel.geo.json");
    }

    public ResourceLocation getTextureResource(EmmentalCheeseWheelTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/emmental_cheese_wheel_block.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/emmental_cheese_wheel_block.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/emmental_cheese_wheel_block.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/emmental_cheese_wheel_block.png");
    }
}

