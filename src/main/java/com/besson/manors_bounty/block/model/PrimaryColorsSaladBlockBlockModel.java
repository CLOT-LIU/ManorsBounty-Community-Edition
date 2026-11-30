package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.PrimaryColorsSaladBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PrimaryColorsSaladBlockBlockModel
extends GeoModel<PrimaryColorsSaladBlockTileEntity> {
    public ResourceLocation getAnimationResource(PrimaryColorsSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/primary_colors_salad.animation.json");
    }

    public ResourceLocation getModelResource(PrimaryColorsSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/primary_colors_salad.geo.json");
    }

    public ResourceLocation getTextureResource(PrimaryColorsSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/primary_colors_salad_block.png");
    }
}

