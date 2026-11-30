package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.SeaPearlSaladBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SeaPearlSaladBlockBlockModel
extends GeoModel<SeaPearlSaladBlockTileEntity> {
    public ResourceLocation getAnimationResource(SeaPearlSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/sea_pearl_salad.animation.json");
    }

    public ResourceLocation getModelResource(SeaPearlSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/sea_pearl_salad.geo.json");
    }

    public ResourceLocation getTextureResource(SeaPearlSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/sea_pearl_salad_block.png");
    }
}

