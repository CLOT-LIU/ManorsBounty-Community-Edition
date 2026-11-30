package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.HalfOfCoconutBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class HalfOfCoconutBlockBlockModel
extends GeoModel<HalfOfCoconutBlockTileEntity> {
    public ResourceLocation getAnimationResource(HalfOfCoconutBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/half_of_coconut.animation.json");
    }

    public ResourceLocation getModelResource(HalfOfCoconutBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/half_of_coconut.geo.json");
    }

    public ResourceLocation getTextureResource(HalfOfCoconutBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/half_of_coconut_block.png");
    }
}

