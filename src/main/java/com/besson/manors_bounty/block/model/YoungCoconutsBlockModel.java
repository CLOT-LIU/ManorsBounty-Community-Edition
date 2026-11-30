package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.YoungCoconutsTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class YoungCoconutsBlockModel
extends GeoModel<YoungCoconutsTileEntity> {
    public ResourceLocation getAnimationResource(YoungCoconutsTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/young_coconut_2.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/young_coconut_3.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/young_coconut_4.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/young_coconut_1.animation.json");
    }

    public ResourceLocation getModelResource(YoungCoconutsTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/young_coconut_2.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/young_coconut_3.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/young_coconut_4.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/young_coconut_1.geo.json");
    }

    public ResourceLocation getTextureResource(YoungCoconutsTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/young_coconut_2.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/young_coconut_3.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/young_coconut_4.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/young_coconut_1.png");
    }
}

