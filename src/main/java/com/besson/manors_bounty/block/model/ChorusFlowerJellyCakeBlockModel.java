package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.ChorusFlowerJellyCakeTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ChorusFlowerJellyCakeBlockModel
extends GeoModel<ChorusFlowerJellyCakeTileEntity> {
    public ResourceLocation getAnimationResource(ChorusFlowerJellyCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/chorus_flower_jelly_cake_1.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/chorus_flower_jelly_cake_2.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/chorus_flower_jelly_cake_3.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/chorus_flower_jelly_cake.animation.json");
    }

    public ResourceLocation getModelResource(ChorusFlowerJellyCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/chorus_flower_jelly_cake_1.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/chorus_flower_jelly_cake_2.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/chorus_flower_jelly_cake_3.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/chorus_flower_jelly_cake.geo.json");
    }

    public ResourceLocation getTextureResource(ChorusFlowerJellyCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/chorus_flower_jelly_cake.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/chorus_flower_jelly_cake.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/chorus_flower_jelly_cake.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/chorus_flower_jelly_cake.png");
    }
}

