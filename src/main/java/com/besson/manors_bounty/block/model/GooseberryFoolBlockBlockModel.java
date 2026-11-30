package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.GooseberryFoolBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GooseberryFoolBlockBlockModel
extends GeoModel<GooseberryFoolBlockTileEntity> {
    public ResourceLocation getAnimationResource(GooseberryFoolBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/gooseberry_fool.animation.json");
    }

    public ResourceLocation getModelResource(GooseberryFoolBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/gooseberry_fool.geo.json");
    }

    public ResourceLocation getTextureResource(GooseberryFoolBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/gooseberry_fool_block.png");
    }
}

