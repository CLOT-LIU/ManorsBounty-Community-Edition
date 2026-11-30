package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.PrawnAndCornSoupBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PrawnAndCornSoupBlockBlockModel
extends GeoModel<PrawnAndCornSoupBlockTileEntity> {
    public ResourceLocation getAnimationResource(PrawnAndCornSoupBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/prawn_and_corn_soup.animation.json");
    }

    public ResourceLocation getModelResource(PrawnAndCornSoupBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/prawn_and_corn_soup.geo.json");
    }

    public ResourceLocation getTextureResource(PrawnAndCornSoupBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/prawn_and_corn_soup_block.png");
    }
}

