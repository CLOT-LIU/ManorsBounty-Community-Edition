package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.EarlGreyTeaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EarlGreyTeaBlockBlockModel
extends GeoModel<EarlGreyTeaBlockTileEntity> {
    public ResourceLocation getAnimationResource(EarlGreyTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/earl_grey_tea.animation.json");
    }

    public ResourceLocation getModelResource(EarlGreyTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/earl_grey_tea.geo.json");
    }

    public ResourceLocation getTextureResource(EarlGreyTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/earl_grey_tea_block.png");
    }
}

