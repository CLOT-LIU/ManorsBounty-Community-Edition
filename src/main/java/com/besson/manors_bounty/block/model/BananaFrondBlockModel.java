package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.BananaFrondTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BananaFrondBlockModel
extends GeoModel<BananaFrondTileEntity> {
    public ResourceLocation getAnimationResource(BananaFrondTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_frond.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_frond_down.animation.json");
    }

    public ResourceLocation getModelResource(BananaFrondTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_frond.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_frond_down.geo.json");
    }

    public ResourceLocation getTextureResource(BananaFrondTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_frond.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_frond.png");
    }
}

