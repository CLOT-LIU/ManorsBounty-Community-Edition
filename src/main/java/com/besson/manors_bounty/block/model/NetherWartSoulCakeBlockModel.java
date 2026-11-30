package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.NetherWartSoulCakeTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class NetherWartSoulCakeBlockModel
extends GeoModel<NetherWartSoulCakeTileEntity> {
    public ResourceLocation getAnimationResource(NetherWartSoulCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/nether_wart_soul_cake_1.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/nether_wart_soul_cake_2.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/nether_wart_soul_cake_3.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/nether_wart_soul_cake.animation.json");
    }

    public ResourceLocation getModelResource(NetherWartSoulCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/nether_wart_soul_cake_1.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/nether_wart_soul_cake_2.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/nether_wart_soul_cake_3.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/nether_wart_soul_cake.geo.json");
    }

    public ResourceLocation getTextureResource(NetherWartSoulCakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/nether_wart_soul_cake.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/nether_wart_soul_cake.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/nether_wart_soul_cake.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/nether_wart_soul_cake.png");
    }
}

