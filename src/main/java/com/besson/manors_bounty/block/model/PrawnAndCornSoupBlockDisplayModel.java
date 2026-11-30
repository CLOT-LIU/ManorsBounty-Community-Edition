package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.PrawnAndCornSoupBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PrawnAndCornSoupBlockDisplayModel
extends GeoModel<PrawnAndCornSoupBlockDisplayItem> {
    public ResourceLocation getAnimationResource(PrawnAndCornSoupBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/prawn_and_corn_soup.animation.json");
    }

    public ResourceLocation getModelResource(PrawnAndCornSoupBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/prawn_and_corn_soup.geo.json");
    }

    public ResourceLocation getTextureResource(PrawnAndCornSoupBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/prawn_and_corn_soup_block.png");
    }
}

