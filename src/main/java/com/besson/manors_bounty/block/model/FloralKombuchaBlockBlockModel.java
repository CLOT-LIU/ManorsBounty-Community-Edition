package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.FloralKombuchaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FloralKombuchaBlockBlockModel
extends GeoModel<FloralKombuchaBlockTileEntity> {
    public ResourceLocation getAnimationResource(FloralKombuchaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/floral_kombucha.animation.json");
    }

    public ResourceLocation getModelResource(FloralKombuchaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/floral_kombucha.geo.json");
    }

    public ResourceLocation getTextureResource(FloralKombuchaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/floral_kombucha_block.png");
    }
}

