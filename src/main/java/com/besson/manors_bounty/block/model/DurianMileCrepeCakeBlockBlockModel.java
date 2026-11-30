package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.entity.DurianMileCrepeCakeBlockTileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DurianMileCrepeCakeBlockBlockModel
extends GeoModel<DurianMileCrepeCakeBlockTileEntity> {
    public ResourceLocation getAnimationResource(DurianMileCrepeCakeBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/durian_mille_crepe_cake_1.animation.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/durian_mille_crepe_cake_2.animation.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/durian_mille_crepe_cake_3.animation.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/durian_mille_crepe_cake.animation.json");
    }

    public ResourceLocation getModelResource(DurianMileCrepeCakeBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/durian_mille_crepe_cake_1.geo.json");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/durian_mille_crepe_cake_2.geo.json");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/durian_mille_crepe_cake_3.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/durian_mille_crepe_cake.geo.json");
    }

    public ResourceLocation getTextureResource(DurianMileCrepeCakeBlockTileEntity animatable) {
        int blockstate = animatable.blockstateNew;
        if (blockstate == 1) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/durian_mille_crepe_cake_block.png");
        }
        if (blockstate == 2) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/durian_mille_crepe_cake_block.png");
        }
        if (blockstate == 3) {
            return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/durian_mille_crepe_cake_block.png");
        }
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/durian_mille_crepe_cake_block.png");
    }
}

