package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.BorschtBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BorschtBlockBlockModel
extends GeoModel<BorschtBlockTileEntity> {
    public ResourceLocation getAnimationResource(BorschtBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/borscht.animation.json");
    }

    public ResourceLocation getModelResource(BorschtBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/borscht.geo.json");
    }

    public ResourceLocation getTextureResource(BorschtBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/borscht_block.png");
    }
}

