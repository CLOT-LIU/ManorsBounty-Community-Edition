package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.KombuchaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class KombuchaBlockBlockModel
extends GeoModel<KombuchaBlockTileEntity> {
    public ResourceLocation getAnimationResource(KombuchaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/kombucha.animation.json");
    }

    public ResourceLocation getModelResource(KombuchaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/kombucha.geo.json");
    }

    public ResourceLocation getTextureResource(KombuchaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/kombucha_block.png");
    }
}

