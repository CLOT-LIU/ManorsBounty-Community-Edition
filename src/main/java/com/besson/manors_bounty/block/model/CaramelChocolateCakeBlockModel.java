package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.CaramelChocolateCakeTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CaramelChocolateCakeBlockModel
extends GeoModel<CaramelChocolateCakeTileEntity> {
    public ResourceLocation getAnimationResource(CaramelChocolateCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/caramel_chocolate_cake_1.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/caramel_chocolate_cake_2.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/caramel_chocolate_cake_3.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/caramel_chocolate_cake.animation.json");
    }

    public ResourceLocation getModelResource(CaramelChocolateCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/caramel_chocolate_cake_1.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/caramel_chocolate_cake_2.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/caramel_chocolate_cake_3.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/caramel_chocolate_cake.geo.json");
    }

    public ResourceLocation getTextureResource(CaramelChocolateCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/caramel_chocolate_cake.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/caramel_chocolate_cake.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/caramel_chocolate_cake.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/caramel_chocolate_cake.png");
    }
}

