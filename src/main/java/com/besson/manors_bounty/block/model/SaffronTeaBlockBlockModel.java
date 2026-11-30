package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.SaffronTeaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SaffronTeaBlockBlockModel
extends GeoModel<SaffronTeaBlockTileEntity> {
    public ResourceLocation getAnimationResource(SaffronTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/saffron_tea.animation.json");
    }

    public ResourceLocation getModelResource(SaffronTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/saffron_tea.geo.json");
    }

    public ResourceLocation getTextureResource(SaffronTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/saffron_tea_block.png");
    }
}

