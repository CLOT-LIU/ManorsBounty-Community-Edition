package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.PuddingALaModeBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PuddingALaModeBlockBlockModel
extends GeoModel<PuddingALaModeBlockTileEntity> {
    public ResourceLocation getAnimationResource(PuddingALaModeBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pudding_a_la_mode.animation.json");
    }

    public ResourceLocation getModelResource(PuddingALaModeBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pudding_a_la_mode.geo.json");
    }

    public ResourceLocation getTextureResource(PuddingALaModeBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pudding_a_la_mode.png");
    }
}

