package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.BananaFrondSaplingDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BananaFrondSaplingDisplayModel
extends GeoModel<BananaFrondSaplingDisplayItem> {
    public ResourceLocation getAnimationResource(BananaFrondSaplingDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_frond_sapling.animation.json");
    }

    public ResourceLocation getModelResource(BananaFrondSaplingDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_frond_sapling.geo.json");
    }

    public ResourceLocation getTextureResource(BananaFrondSaplingDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_frond_block_none.png");
    }
}

