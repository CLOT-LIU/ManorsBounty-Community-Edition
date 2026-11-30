package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.FigPuddingBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FigPuddingBlockBlockModel
extends GeoModel<FigPuddingBlockTileEntity> {
    public ResourceLocation getAnimationResource(FigPuddingBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/fig_pudding.animation.json");
    }

    public ResourceLocation getModelResource(FigPuddingBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/fig_pudding.geo.json");
    }

    public ResourceLocation getTextureResource(FigPuddingBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/fig_pudding_block.png");
    }
}

