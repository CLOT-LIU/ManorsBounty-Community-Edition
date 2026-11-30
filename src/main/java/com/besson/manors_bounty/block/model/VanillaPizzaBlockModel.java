package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.VanillaPizzaTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class VanillaPizzaBlockModel
extends GeoModel<VanillaPizzaTileEntity> {
    public ResourceLocation getAnimationResource(VanillaPizzaTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/vanilla_pizza_1.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/vanilla_pizza_2.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/vanilla_pizza_3.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/vanilla_pizza.animation.json");
    }

    public ResourceLocation getModelResource(VanillaPizzaTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/vanilla_pizza_1.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/vanilla_pizza_2.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/vanilla_pizza_3.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/vanilla_pizza.geo.json");
    }

    public ResourceLocation getTextureResource(VanillaPizzaTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/vanilla_pizza_block.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/vanilla_pizza_block.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/vanilla_pizza_block.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/vanilla_pizza_block.png");
    }
}

