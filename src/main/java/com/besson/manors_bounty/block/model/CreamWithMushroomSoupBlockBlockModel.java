package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.CreamWithMushroomSoupBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CreamWithMushroomSoupBlockBlockModel
extends GeoModel<CreamWithMushroomSoupBlockTileEntity> {
    public ResourceLocation getAnimationResource(CreamWithMushroomSoupBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cream_with_mushroom_soup.animation.json");
    }

    public ResourceLocation getModelResource(CreamWithMushroomSoupBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cream_with_mushroom_soup.geo.json");
    }

    public ResourceLocation getTextureResource(CreamWithMushroomSoupBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cream_with_mushroom_soup_block.png");
    }
}

