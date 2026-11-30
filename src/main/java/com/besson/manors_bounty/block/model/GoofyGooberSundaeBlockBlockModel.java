package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.GoofyGooberSundaeBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GoofyGooberSundaeBlockBlockModel
extends GeoModel<GoofyGooberSundaeBlockTileEntity> {
    public ResourceLocation getAnimationResource(GoofyGooberSundaeBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/goofy_goober_sundae.animation.json");
    }

    public ResourceLocation getModelResource(GoofyGooberSundaeBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/goofy_goober_sundae.geo.json");
    }

    public ResourceLocation getTextureResource(GoofyGooberSundaeBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/goofy_goober_sundae_block.png");
    }
}

