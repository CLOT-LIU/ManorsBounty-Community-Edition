package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.SuanmeitangBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SuanmeitangBlockBlockModel
extends GeoModel<SuanmeitangBlockTileEntity> {
    public ResourceLocation getAnimationResource(SuanmeitangBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/suanmeitang.animation.json");
    }

    public ResourceLocation getModelResource(SuanmeitangBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/suanmeitang.geo.json");
    }

    public ResourceLocation getTextureResource(SuanmeitangBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/suanmeitang_block.png");
    }
}

