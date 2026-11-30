package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.RedVelvetHotCocoaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RedVelvetHotCocoaBlockBlockModel
extends GeoModel<RedVelvetHotCocoaBlockTileEntity> {
    public ResourceLocation getAnimationResource(RedVelvetHotCocoaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/red_velvet_hot_cocoa.animation.json");
    }

    public ResourceLocation getModelResource(RedVelvetHotCocoaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/red_velvet_hot_cocoa.geo.json");
    }

    public ResourceLocation getTextureResource(RedVelvetHotCocoaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/red_velvet_hot_cocoa_block.png");
    }
}

