package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.PicnicMatInfiniteTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PicnicMatInfiniteBlockModel
extends GeoModel<PicnicMatInfiniteTileEntity> {
    public ResourceLocation getAnimationResource(PicnicMatInfiniteTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/16x_normal_carpet.animation.json");
    }

    public ResourceLocation getModelResource(PicnicMatInfiniteTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/16x_normal_carpet.geo.json");
    }

    public ResourceLocation getTextureResource(PicnicMatInfiniteTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/picnic_mat_infinite.png");
    }
}

