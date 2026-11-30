package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.NetherWartSoulCakeDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class NetherWartSoulCakeDisplayModel
extends GeoModel<NetherWartSoulCakeDisplayItem> {
    public ResourceLocation getAnimationResource(NetherWartSoulCakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/nether_wart_soul_cake.animation.json");
    }

    public ResourceLocation getModelResource(NetherWartSoulCakeDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/nether_wart_soul_cake.geo.json");
    }

    public ResourceLocation getTextureResource(NetherWartSoulCakeDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/nether_wart_soul_cake.png");
    }
}

