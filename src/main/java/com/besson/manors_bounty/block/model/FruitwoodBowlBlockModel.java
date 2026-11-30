package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.FruitwoodBowlTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FruitwoodBowlBlockModel
extends GeoModel<FruitwoodBowlTileEntity> {
    public ResourceLocation getAnimationResource(FruitwoodBowlTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/fruitwood_bowl.animation.json");
    }

    public ResourceLocation getModelResource(FruitwoodBowlTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/fruitwood_bowl.geo.json");
    }

    public ResourceLocation getTextureResource(FruitwoodBowlTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/fruitwood_bowl_block.png");
    }
}

