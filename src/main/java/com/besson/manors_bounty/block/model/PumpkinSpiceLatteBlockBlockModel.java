package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.PumpkinSpiceLatteBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PumpkinSpiceLatteBlockBlockModel
extends GeoModel<PumpkinSpiceLatteBlockTileEntity> {
    public ResourceLocation getAnimationResource(PumpkinSpiceLatteBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/pumpkin_spice_latte.animation.json");
    }

    public ResourceLocation getModelResource(PumpkinSpiceLatteBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/pumpkin_spice_latte.geo.json");
    }

    public ResourceLocation getTextureResource(PumpkinSpiceLatteBlockTileEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/pumpkin_spice_latte_block.png");
    }
}

