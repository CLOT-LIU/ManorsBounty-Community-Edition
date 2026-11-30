package com.besson.manors_bounty.block.model;

import com.besson.manors_bounty.block.display.DurianMileCrepeCakeBlockDisplayItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DurianMileCrepeCakeBlockDisplayModel
extends GeoModel<DurianMileCrepeCakeBlockDisplayItem> {
    public ResourceLocation getAnimationResource(DurianMileCrepeCakeBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/durian_mille_crepe_cake.animation.json");
    }

    public ResourceLocation getModelResource(DurianMileCrepeCakeBlockDisplayItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/durian_mille_crepe_cake.geo.json");
    }

    public ResourceLocation getTextureResource(DurianMileCrepeCakeBlockDisplayItem entity) {
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/block/durian_mille_crepe_cake_block.png");
    }
}

