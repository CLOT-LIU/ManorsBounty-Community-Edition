package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.MagicCircleCarpetTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MagicCircleCarpetBlockModel
extends GeoModel<MagicCircleCarpetTileEntity> {
    public ResourceLocation getAnimationResource(MagicCircleCarpetTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/magic_circle_carpet.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/magic_circle_carpet_down.animation.json");
    }

    public ResourceLocation getModelResource(MagicCircleCarpetTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/magic_circle_carpet.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/magic_circle_carpet_down.geo.json");
    }

    public ResourceLocation getTextureResource(MagicCircleCarpetTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/magic_circle_carpet.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/magic_circle_carpet.png");
    }
}

