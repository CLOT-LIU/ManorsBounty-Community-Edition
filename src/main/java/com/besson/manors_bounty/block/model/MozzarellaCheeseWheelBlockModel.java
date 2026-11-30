package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.MozzarellaCheeseWheelTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MozzarellaCheeseWheelBlockModel
extends GeoModel<MozzarellaCheeseWheelTileEntity> {
    public ResourceLocation getAnimationResource(MozzarellaCheeseWheelTileEntity animatable) {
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

    public ResourceLocation getModelResource(MozzarellaCheeseWheelTileEntity animatable) {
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

    public ResourceLocation getTextureResource(MozzarellaCheeseWheelTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/mozzarella_cheese_wheel_block.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/mozzarella_cheese_wheel_block.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/mozzarella_cheese_wheel_block.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/mozzarella_cheese_wheel_block.png");
    }
}

