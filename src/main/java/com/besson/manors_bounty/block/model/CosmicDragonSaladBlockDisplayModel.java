package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.CosmicDragonSaladBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CosmicDragonSaladBlockDisplayModel
extends GeoModel<CosmicDragonSaladBlockDisplayItem> {
    public ResourceLocation getAnimationResource(CosmicDragonSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/cosmic_dragon_salad.animation.json");
    }

    public ResourceLocation getModelResource(CosmicDragonSaladBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/cosmic_dragon_salad.geo.json");
    }

    public ResourceLocation getTextureResource(CosmicDragonSaladBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/cosmic_dragon_salad_block.png");
    }
}

