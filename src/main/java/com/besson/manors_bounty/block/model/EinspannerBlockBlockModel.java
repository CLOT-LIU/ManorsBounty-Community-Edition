package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.EinspannerBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EinspannerBlockBlockModel
extends GeoModel<EinspannerBlockTileEntity> {
    public ResourceLocation getAnimationResource(EinspannerBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/einspanner.animation.json");
    }

    public ResourceLocation getModelResource(EinspannerBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/einspanner.geo.json");
    }

    public ResourceLocation getTextureResource(EinspannerBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/einspanner_block.png");
    }
}

