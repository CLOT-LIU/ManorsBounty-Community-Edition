package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.MelonSaladBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MelonSaladBlockBlockModel
extends GeoModel<MelonSaladBlockTileEntity> {
    public ResourceLocation getAnimationResource(MelonSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/melon_salad.animation.json");
    }

    public ResourceLocation getModelResource(MelonSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/melon_salad.geo.json");
    }

    public ResourceLocation getTextureResource(MelonSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/melon_salad_block.png");
    }
}

