package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.FruitFlavoredKombuchaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FruitFlavoredKombuchaBlockBlockModel
extends GeoModel<FruitFlavoredKombuchaBlockTileEntity> {
    public ResourceLocation getAnimationResource(FruitFlavoredKombuchaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/fruit_flavored_kombucha.animation.json");
    }

    public ResourceLocation getModelResource(FruitFlavoredKombuchaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/fruit_flavored_kombucha.geo.json");
    }

    public ResourceLocation getTextureResource(FruitFlavoredKombuchaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/fruit_flavored_kombucha_block.png");
    }
}

