package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.OchazukeBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class OchazukeBlockBlockModel
extends GeoModel<OchazukeBlockTileEntity> {
    public ResourceLocation getAnimationResource(OchazukeBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/ochazuke.animation.json");
    }

    public ResourceLocation getModelResource(OchazukeBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/ochazuke.geo.json");
    }

    public ResourceLocation getTextureResource(OchazukeBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/ochazuke_block.png");
    }
}

