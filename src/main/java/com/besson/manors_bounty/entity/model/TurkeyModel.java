package com.besson.manors_bounty.entity.model;

import com.besson.manors_bounty.entity.TurkeyEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class TurkeyModel
extends GeoModel<TurkeyEntity> {
    public ResourceLocation getAnimationResource(TurkeyEntity entity) {
        return entity.isBaby() ? ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/baby_turkey.animation.json") : ResourceLocation.fromNamespaceAndPath("manors_bounty", "animations/turkey.animation.json");
    }

    public ResourceLocation getModelResource(TurkeyEntity entity) {
        return entity.isBaby() ? ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/baby_turkey.geo.json") : ResourceLocation.fromNamespaceAndPath("manors_bounty", "geo/turkey.geo.json");
    }

    public ResourceLocation getTextureResource(TurkeyEntity entity) {
        String baseTexture = entity.isBaby() ? "baby_turkey" : entity.getTexture();
        return ResourceLocation.fromNamespaceAndPath("manors_bounty", "textures/entities/" + baseTexture + ".png");
    }

    public void setCustomAnimations(TurkeyEntity animatable, long instanceId, AnimationState<TurkeyEntity> animationState) {
        EntityModelData entityData;
        super.setCustomAnimations(animatable, instanceId, animationState);
        CoreGeoBone head = this.getAnimationProcessor().getBone("head");
        if (head != null && (entityData = (EntityModelData)animationState.getData(DataTickets.ENTITY_MODEL_DATA)) != null) {
            head.setRotX(entityData.headPitch() * ((float)Math.PI / 180));
            head.setRotY(entityData.netHeadYaw() * ((float)Math.PI / 180));
        }
    }
}

