package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.BananaFrondBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BananaFrondBlockDisplayModel
extends GeoModel<BananaFrondBlockDisplayItem> {
    public ResourceLocation getAnimationResource(BananaFrondBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/banana_frond_block.animation.json");
    }

    public ResourceLocation getModelResource(BananaFrondBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/banana_frond_block.geo.json");
    }

    public ResourceLocation getTextureResource(BananaFrondBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/banana_frond_block_none.png");
    }
}

