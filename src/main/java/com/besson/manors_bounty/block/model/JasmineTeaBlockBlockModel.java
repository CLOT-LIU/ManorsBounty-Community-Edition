package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.JasmineTeaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class JasmineTeaBlockBlockModel
extends GeoModel<JasmineTeaBlockTileEntity> {
    public ResourceLocation getAnimationResource(JasmineTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/jasmine_tea.animation.json");
    }

    public ResourceLocation getModelResource(JasmineTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/jasmine_tea.geo.json");
    }

    public ResourceLocation getTextureResource(JasmineTeaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/jasmine_tea_block.png");
    }
}

