package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.CreamWithMushroomSoupBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CreamWithMushroomSoupBlockDisplayModel
extends GeoModel<CreamWithMushroomSoupBlockDisplayItem> {
    public ResourceLocation getAnimationResource(CreamWithMushroomSoupBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cream_with_mushroom_soup.animation.json");
    }

    public ResourceLocation getModelResource(CreamWithMushroomSoupBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cream_with_mushroom_soup.geo.json");
    }

    public ResourceLocation getTextureResource(CreamWithMushroomSoupBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cream_with_mushroom_soup_block.png");
    }
}

