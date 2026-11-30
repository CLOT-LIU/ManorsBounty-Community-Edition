package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.RosaSaladBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RosaSaladBlockBlockModel
extends GeoModel<RosaSaladBlockTileEntity> {
    public ResourceLocation getAnimationResource(RosaSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/rosa_salad.animation.json");
    }

    public ResourceLocation getModelResource(RosaSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/rosa_salad.geo.json");
    }

    public ResourceLocation getTextureResource(RosaSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/rosa_salad_block.png");
    }
}

