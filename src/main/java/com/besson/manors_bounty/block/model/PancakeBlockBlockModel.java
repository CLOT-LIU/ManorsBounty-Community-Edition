package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.PancakeBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PancakeBlockBlockModel
extends GeoModel<PancakeBlockTileEntity> {
    public ResourceLocation getAnimationResource(PancakeBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pancake.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pancake.animation.json");
    }

    public ResourceLocation getModelResource(PancakeBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pancake.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pancake.geo.json");
    }

    public ResourceLocation getTextureResource(PancakeBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pancake_block_honey.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pancake_block.png");
    }
}

