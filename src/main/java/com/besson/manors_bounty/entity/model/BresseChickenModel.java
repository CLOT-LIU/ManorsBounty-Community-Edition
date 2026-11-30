package com.besson.manors_bounty.entity.model;

import com.besson.manors_bounty.entity.BresseChickenEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class BresseChickenModel
extends GeoModel<BresseChickenEntity> {
    public ResourceLocation getAnimationResource(BresseChickenEntity entity) {
        return entity.isBaby() ? ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/baby_bresse_chicken.animation.json") : ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/bresse_chicken.animation.json");
    }

    public ResourceLocation getModelResource(BresseChickenEntity entity) {
        return entity.isBaby() ? ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/baby_bresse_chicken.geo.json") : ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/bresse_chicken.geo.json");
    }

    public ResourceLocation getTextureResource(BresseChickenEntity entity) {
        String baseTexture = entity.isBaby() ? "baby_bresse_chicken" : entity.getTexture();
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/entities/" + baseTexture + ".png");
    }

    public void setCustomAnimations(BresseChickenEntity animatable, long instanceId, AnimationState<BresseChickenEntity> animationState) {
        EntityModelData entityData;
        super.setCustomAnimations(animatable, instanceId, animationState);
        CoreGeoBone head = this.getAnimationProcessor().getBone("head");
        if (head != null && (entityData = (EntityModelData)animationState.getData(DataTickets.ENTITY_MODEL_DATA)) != null) {
            head.setRotX(entityData.headPitch() * ((float)Math.PI / 180));
            head.setRotY(entityData.netHeadYaw() * ((float)Math.PI / 180));
        }
    }
}

