package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.BlackTeaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BlackTeaBlockBlockModel
extends GeoModel<BlackTeaBlockTileEntity> {
    public ResourceLocation getAnimationResource(BlackTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/black_tea.animation.json");
    }

    public ResourceLocation getModelResource(BlackTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/black_tea.geo.json");
    }

    public ResourceLocation getTextureResource(BlackTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/black_tea_block.png");
    }
}

