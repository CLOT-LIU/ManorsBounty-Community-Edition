package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.DragonFruitSliceBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DragonFruitSliceBlockBlockModel
extends GeoModel<DragonFruitSliceBlockTileEntity> {
    public ResourceLocation getAnimationResource(DragonFruitSliceBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/dragon_fruit_slice_block.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/dragon_fruit_slice_block.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/dragon_fruit_slice_block.animation.json");
        }
        if (blockstate == 4) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/dragon_fruit_slice_block.animation.json");
        }
        if (blockstate == 5) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/dragon_fruit_slice_block.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/dragon_fruit_slice_block.animation.json");
    }

    public ResourceLocation getModelResource(DragonFruitSliceBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/dragon_fruit_slice_block.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/dragon_fruit_slice_block.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/dragon_fruit_slice_block.geo.json");
        }
        if (blockstate == 4) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/dragon_fruit_slice_block.geo.json");
        }
        if (blockstate == 5) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/dragon_fruit_slice_block.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/dragon_fruit_slice_block.geo.json");
    }

    public ResourceLocation getTextureResource(DragonFruitSliceBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/dragon_fruit_slice_block_2.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/dragon_fruit_slice_block_3.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/dragon_fruit_slice_block_4.png");
        }
        if (blockstate == 4) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/dragon_fruit_slice_block_5.png");
        }
        if (blockstate == 5) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/dragon_fruit_slice_block_6.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/dragon_fruit_slice_block_1.png");
    }
}

