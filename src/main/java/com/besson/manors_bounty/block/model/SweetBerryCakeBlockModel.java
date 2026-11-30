package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.SweetBerryCakeTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SweetBerryCakeBlockModel
extends GeoModel<SweetBerryCakeTileEntity> {
    public ResourceLocation getAnimationResource(SweetBerryCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/sweet_berry_cake_1.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/sweet_berry_cake_2.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/sweet_berry_cake_3.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/sweet_berry_cake.animation.json");
    }

    public ResourceLocation getModelResource(SweetBerryCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/sweet_berry_cake_1.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/sweet_berry_cake_2.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/sweet_berry_cake_3.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/sweet_berry_cake.geo.json");
    }

    public ResourceLocation getTextureResource(SweetBerryCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/sweet_berry_cake.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/sweet_berry_cake.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/sweet_berry_cake.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/sweet_berry_cake.png");
    }
}

