package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.GreenTeaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GreenTeaBlockBlockModel
extends GeoModel<GreenTeaBlockTileEntity> {
    public ResourceLocation getAnimationResource(GreenTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/green_tea.animation.json");
    }

    public ResourceLocation getModelResource(GreenTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/green_tea.geo.json");
    }

    public ResourceLocation getTextureResource(GreenTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/green_tea_block.png");
    }
}

