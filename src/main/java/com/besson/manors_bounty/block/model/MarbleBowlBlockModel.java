package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.MarbleBowlTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MarbleBowlBlockModel
extends GeoModel<MarbleBowlTileEntity> {
    public ResourceLocation getAnimationResource(MarbleBowlTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/marble_bowl.animation.json");
    }

    public ResourceLocation getModelResource(MarbleBowlTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/marble_bowl.geo.json");
    }

    public ResourceLocation getTextureResource(MarbleBowlTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/marble_bowl.png");
    }
}

