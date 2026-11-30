package com.besson.manors_bounty.entity.model;

import com.besson.manors_bounty.entity.MallardDuckEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class MallardDuckModel
extends GeoModel<MallardDuckEntity> {
    public ResourceLocation getAnimationResource(MallardDuckEntity entity) {
        return entity.isBaby() ? ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/baby_mallard_duck.animation.json") : ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/mallard_duck.animation.json");
    }

    public ResourceLocation getModelResource(MallardDuckEntity entity) {
        return entity.isBaby() ? ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/baby_mallard_duck.geo.json") : ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/mallard_duck.geo.json");
    }

    public ResourceLocation getTextureResource(MallardDuckEntity entity) {
        String baseTexture = entity.isBaby() ? "baby_mallard_duck" : entity.getTexture();
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/entities/" + baseTexture + ".png");
    }

    public void setCustomAnimations(MallardDuckEntity animatable, long instanceId, AnimationState<MallardDuckEntity> animationState) {
        EntityModelData entityData;
        super.setCustomAnimations(animatable, instanceId, animationState);
        CoreGeoBone head = this.getAnimationProcessor().getBone("head");
        if (head != null && (entityData = (EntityModelData)animationState.getData(DataTickets.ENTITY_MODEL_DATA)) != null) {
            head.setRotX(entityData.headPitch() * ((float)Math.PI / 180));
            head.setRotY(entityData.netHeadYaw() * ((float)Math.PI / 180));
        }
    }
}

