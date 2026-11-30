package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.BananaTreeBunchTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BananaTreeBunchBlockModel
extends GeoModel<BananaTreeBunchTileEntity> {
    public ResourceLocation getAnimationResource(BananaTreeBunchTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_bunch_2.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_bunch_3.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_bunch_1.animation.json");
    }

    public ResourceLocation getModelResource(BananaTreeBunchTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_bunch_2.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_bunch_3.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_bunch_1.geo.json");
    }

    public ResourceLocation getTextureResource(BananaTreeBunchTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_bunch_2.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_bunch.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_bunch_1.png");
    }
}

