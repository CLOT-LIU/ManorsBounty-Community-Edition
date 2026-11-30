package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.GoofyGooberSundaeBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GoofyGooberSundaeBlockDisplayModel
extends GeoModel<GoofyGooberSundaeBlockDisplayItem> {
    public ResourceLocation getAnimationResource(GoofyGooberSundaeBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/goofy_goober_sundae.animation.json");
    }

    public ResourceLocation getModelResource(GoofyGooberSundaeBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/goofy_goober_sundae.geo.json");
    }

    public ResourceLocation getTextureResource(GoofyGooberSundaeBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/goofy_goober_sundae_block.png");
    }
}

