package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.ChocolateMuffinBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ChocolateMuffinBlockBlockModel
extends GeoModel<ChocolateMuffinBlockTileEntity> {
    public ResourceLocation getAnimationResource(ChocolateMuffinBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/muffin_2.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/muffin_3.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/muffin_4.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/muffin.animation.json");
    }

    public ResourceLocation getModelResource(ChocolateMuffinBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/muffin_2.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/muffin_3.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/muffin_4.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/muffin.geo.json");
    }

    public ResourceLocation getTextureResource(ChocolateMuffinBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/chocolate_muffin_block.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/chocolate_muffin_block.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/chocolate_muffin_block.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/chocolate_muffin_block.png");
    }
}

