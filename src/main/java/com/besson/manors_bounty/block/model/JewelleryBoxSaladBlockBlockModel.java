package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.JewelleryBoxSaladBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class JewelleryBoxSaladBlockBlockModel
extends GeoModel<JewelleryBoxSaladBlockTileEntity> {
    public ResourceLocation getAnimationResource(JewelleryBoxSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/jewellery_box_salad.animation.json");
    }

    public ResourceLocation getModelResource(JewelleryBoxSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/jewellery_box_salad.geo.json");
    }

    public ResourceLocation getTextureResource(JewelleryBoxSaladBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/jewellery_box_salad.png");
    }
}

