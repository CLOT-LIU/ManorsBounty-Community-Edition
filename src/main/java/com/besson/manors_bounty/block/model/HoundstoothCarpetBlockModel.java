package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.HoundstoothCarpetTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class HoundstoothCarpetBlockModel
extends GeoModel<HoundstoothCarpetTileEntity> {
    public ResourceLocation getAnimationResource(HoundstoothCarpetTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/houndstooth_carpet.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/houndstooth_carpet_down.animation.json");
    }

    public ResourceLocation getModelResource(HoundstoothCarpetTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/houndstooth_carpet.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/houndstooth_carpet_down.geo.json");
    }

    public ResourceLocation getTextureResource(HoundstoothCarpetTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/houndstooth_carpet.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/houndstooth_carpet.png");
    }
}

