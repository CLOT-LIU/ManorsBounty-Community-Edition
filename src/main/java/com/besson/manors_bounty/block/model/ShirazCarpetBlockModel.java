package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.ShirazCarpetTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ShirazCarpetBlockModel
extends GeoModel<ShirazCarpetTileEntity> {
    public ResourceLocation getAnimationResource(ShirazCarpetTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/shiraz_carpet.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/shiraz_carpet_down.animation.json");
    }

    public ResourceLocation getModelResource(ShirazCarpetTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/shiraz_carpet.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/shiraz_carpet_down.geo.json");
    }

    public ResourceLocation getTextureResource(ShirazCarpetTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/shiraz_carpet.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/shiraz_carpet.png");
    }
}

