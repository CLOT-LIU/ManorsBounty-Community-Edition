package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.CherriesPieTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CherriesPieBlockModel
extends GeoModel<CherriesPieTileEntity> {
    public ResourceLocation getAnimationResource(CherriesPieTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/big_pie_1.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/big_pie_2.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/big_pie_3.animation.json");
        }
        if (blockstate == 4) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/big_pie_4.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/big_pie_slice.animation.json");
    }

    public ResourceLocation getModelResource(CherriesPieTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/big_pie_1.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/big_pie_2.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/big_pie_3.geo.json");
        }
        if (blockstate == 4) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/big_pie_4.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/big_pie_slice.geo.json");
    }

    public ResourceLocation getTextureResource(CherriesPieTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cherries_pie.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cherries_pie.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cherries_pie.png");
        }
        if (blockstate == 4) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cherries_pie.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cherries_pie.png");
    }
}

