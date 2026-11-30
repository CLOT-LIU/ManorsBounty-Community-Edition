package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.EspressoConPannaBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EspressoConPannaBlockBlockModel
extends GeoModel<EspressoConPannaBlockTileEntity> {
    public ResourceLocation getAnimationResource(EspressoConPannaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/espresso_con_panna.animation.json");
    }

    public ResourceLocation getModelResource(EspressoConPannaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/espresso_con_panna.geo.json");
    }

    public ResourceLocation getTextureResource(EspressoConPannaBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/espresso_con_panna_block.png");
    }
}

