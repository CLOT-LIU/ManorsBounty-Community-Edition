package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.BananaFrondSaplingTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BananaFrondSaplingBlockModel
extends GeoModel<BananaFrondSaplingTileEntity> {
    public ResourceLocation getAnimationResource(BananaFrondSaplingTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_frond_sapling.animation.json");
    }

    public ResourceLocation getModelResource(BananaFrondSaplingTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_frond_sapling.geo.json");
    }

    public ResourceLocation getTextureResource(BananaFrondSaplingTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_frond_block_none.png");
    }
}

