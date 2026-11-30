package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.CornflakesBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CornflakesBlockBlockModel
extends GeoModel<CornflakesBlockTileEntity> {
    public ResourceLocation getAnimationResource(CornflakesBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cornflakes.animation.json");
    }

    public ResourceLocation getModelResource(CornflakesBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cornflakes.geo.json");
    }

    public ResourceLocation getTextureResource(CornflakesBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cornflakes_block.png");
    }
}

