package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.StrawberryShortcakeTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class StrawberryShortcakeBlockModel
extends GeoModel<StrawberryShortcakeTileEntity> {
    public ResourceLocation getAnimationResource(StrawberryShortcakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/strawberry_shortcake_1.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/strawberry_shortcake_2.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/strawberry_shortcake_3.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/strawberry_shortcake.animation.json");
    }

    public ResourceLocation getModelResource(StrawberryShortcakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/strawberry_shortcake_1.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/strawberry_shortcake_2.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/strawberry_shortcake_3.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/strawberry_shortcake.geo.json");
    }

    public ResourceLocation getTextureResource(StrawberryShortcakeTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/strawberry_shortcake.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/strawberry_shortcake.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/strawberry_shortcake.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/strawberry_shortcake.png");
    }
}

