package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.DragonFruitSliceBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DragonFruitSliceBlockDisplayModel
extends GeoModel<DragonFruitSliceBlockDisplayItem> {
    public ResourceLocation getAnimationResource(DragonFruitSliceBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/dragon_fruit_slice_block.animation.json");
    }

    public ResourceLocation getModelResource(DragonFruitSliceBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/dragon_fruit_slice_block.geo.json");
    }

    public ResourceLocation getTextureResource(DragonFruitSliceBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/dragon_fruit_slice_block_1.png");
    }
}

