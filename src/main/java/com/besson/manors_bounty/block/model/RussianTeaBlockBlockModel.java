package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.RussianTeaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RussianTeaBlockBlockModel
extends GeoModel<RussianTeaBlockTileEntity> {
    public ResourceLocation getAnimationResource(RussianTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/russian_tea.animation.json");
    }

    public ResourceLocation getModelResource(RussianTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/russian_tea.geo.json");
    }

    public ResourceLocation getTextureResource(RussianTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/russian_tea_block.png");
    }
}

