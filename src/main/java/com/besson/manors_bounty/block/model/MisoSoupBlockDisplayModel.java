package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.MisoSoupBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MisoSoupBlockDisplayModel
extends GeoModel<MisoSoupBlockDisplayItem> {
    public ResourceLocation getAnimationResource(MisoSoupBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/miso_soup.animation.json");
    }

    public ResourceLocation getModelResource(MisoSoupBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/miso_soup.geo.json");
    }

    public ResourceLocation getTextureResource(MisoSoupBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/miso_soup_block.png");
    }
}

