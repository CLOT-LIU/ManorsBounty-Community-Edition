package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.BananaFrondBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BananaFrondBlockBlockModel
extends GeoModel<BananaFrondBlockTileEntity> {
    public ResourceLocation getAnimationResource(BananaFrondBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_frond_block.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_frond_block.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_frond_block.animation.json");
    }

    public ResourceLocation getModelResource(BananaFrondBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_frond_block.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_frond_block.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_frond_block.geo.json");
    }

    public ResourceLocation getTextureResource(BananaFrondBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_frond_block.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_frond_block.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_frond_block_none.png");
    }
}

