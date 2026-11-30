package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.BananaBunchTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BananaBunchBlockModel
extends GeoModel<BananaBunchTileEntity> {
    public ResourceLocation getAnimationResource(BananaBunchTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_bunch.animation.json");
    }

    public ResourceLocation getModelResource(BananaBunchTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_bunch.geo.json");
    }

    public ResourceLocation getTextureResource(BananaBunchTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_bunch.png");
    }
}

