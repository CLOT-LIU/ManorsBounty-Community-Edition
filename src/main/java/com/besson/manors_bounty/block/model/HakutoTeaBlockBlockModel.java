package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.HakutoTeaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class HakutoTeaBlockBlockModel
extends GeoModel<HakutoTeaBlockTileEntity> {
    public ResourceLocation getAnimationResource(HakutoTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/hakuto_tea.animation.json");
    }

    public ResourceLocation getModelResource(HakutoTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/hakuto_tea.geo.json");
    }

    public ResourceLocation getTextureResource(HakutoTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/hakuto_tea_block.png");
    }
}

