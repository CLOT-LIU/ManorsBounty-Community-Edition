package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.CosmicDragonSaladBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CosmicDragonSaladBlockBlockModel
extends GeoModel<CosmicDragonSaladBlockTileEntity> {
    public ResourceLocation getAnimationResource(CosmicDragonSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cosmic_dragon_salad.animation.json");
    }

    public ResourceLocation getModelResource(CosmicDragonSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cosmic_dragon_salad.geo.json");
    }

    public ResourceLocation getTextureResource(CosmicDragonSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cosmic_dragon_salad_block.png");
    }
}

