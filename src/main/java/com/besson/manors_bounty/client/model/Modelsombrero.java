package com.besson.manors_bounty.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class Modelsombrero<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("manors_bounty", "modelsombrero"), "main");
    public final ModelPart head;
    public final ModelPart balls;
    public final ModelPart ball;
    public final ModelPart ball2;
    public final ModelPart ball3;
    public final ModelPart ball4;
    public final ModelPart balls2;
    public final ModelPart ball5;
    public final ModelPart ball6;
    public final ModelPart ball7;
    public final ModelPart ball8;
    public final ModelPart balls3;
    public final ModelPart ball9;
    public final ModelPart ball10;
    public final ModelPart balls4;
    public final ModelPart ball11;
    public final ModelPart ball12;

    public Modelsombrero(ModelPart root) {
        this.head = root.getChild("head");
        this.balls = this.head.getChild("balls");
        this.ball = this.balls.getChild("ball");
        this.ball2 = this.balls.getChild("ball2");
        this.ball3 = this.balls.getChild("ball3");
        this.ball4 = this.balls.getChild("ball4");
        this.balls2 = this.head.getChild("balls2");
        this.ball5 = this.balls2.getChild("ball5");
        this.ball6 = this.balls2.getChild("ball6");
        this.ball7 = this.balls2.getChild("ball7");
        this.ball8 = this.balls2.getChild("ball8");
        this.balls3 = this.head.getChild("balls3");
        this.ball9 = this.balls3.getChild("ball9");
        this.ball10 = this.balls3.getChild("ball10");
        this.balls4 = this.head.getChild("balls4");
        this.ball11 = this.balls4.getChild("ball11");
        this.ball12 = this.balls4.getChild("ball12");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-7.5f, -10.3f, -7.5f, 15.0f, 3.0f, 15.0f, new CubeDeformation(0.0f)).texOffs(0, 18).addBox(-3.0f, -14.29f, -3.0f, 6.0f, 7.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition balls = head.addOrReplaceChild("balls", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)-5.0f, (float)0.0f));
        PartDefinition ball = balls.addOrReplaceChild("ball", CubeListBuilder.create().texOffs(24, 22).addBox(6.0f, -2.1f, 6.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).texOffs(24, 18).addBox(6.0f, -2.1f, 6.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition ball2 = balls.addOrReplaceChild("ball2", CubeListBuilder.create().texOffs(24, 22).addBox(1.5f, -2.1f, 6.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).texOffs(24, 18).addBox(1.5f, -2.1f, 6.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition ball3 = balls.addOrReplaceChild("ball3", CubeListBuilder.create().texOffs(24, 22).mirror().addBox(-3.5f, -2.1f, 6.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).mirror(false).texOffs(24, 18).mirror().addBox(-3.5f, -2.1f, 6.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition ball4 = balls.addOrReplaceChild("ball4", CubeListBuilder.create().texOffs(24, 22).mirror().addBox(-8.0f, -2.1f, 6.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).mirror(false).texOffs(24, 18).mirror().addBox(-8.0f, -2.1f, 6.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition balls2 = head.addOrReplaceChild("balls2", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)-5.0f, (float)0.0f));
        PartDefinition ball5 = balls2.addOrReplaceChild("ball5", CubeListBuilder.create().texOffs(24, 22).addBox(6.0f, -2.1f, -8.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).texOffs(24, 18).addBox(6.0f, -2.1f, -8.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition ball6 = balls2.addOrReplaceChild("ball6", CubeListBuilder.create().texOffs(24, 22).addBox(1.5f, -2.1f, -8.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).texOffs(24, 18).addBox(1.5f, -2.1f, -8.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition ball7 = balls2.addOrReplaceChild("ball7", CubeListBuilder.create().texOffs(24, 22).mirror().addBox(-3.5f, -2.1f, -8.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).mirror(false).texOffs(24, 18).mirror().addBox(-3.5f, -2.1f, -8.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition ball8 = balls2.addOrReplaceChild("ball8", CubeListBuilder.create().texOffs(24, 22).mirror().addBox(-8.0f, -2.1f, -8.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).mirror(false).texOffs(24, 18).mirror().addBox(-8.0f, -2.1f, -8.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition balls3 = head.addOrReplaceChild("balls3", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)-5.0f, (float)0.0f));
        PartDefinition ball9 = balls3.addOrReplaceChild("ball9", CubeListBuilder.create().texOffs(24, 22).addBox(6.0f, -2.1f, -3.5f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).texOffs(24, 18).addBox(6.0f, -2.1f, -3.5f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition ball10 = balls3.addOrReplaceChild("ball10", CubeListBuilder.create().texOffs(24, 22).mirror().addBox(6.0f, -2.1f, 1.5f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).mirror(false).texOffs(24, 18).mirror().addBox(6.0f, -2.1f, 1.5f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition balls4 = head.addOrReplaceChild("balls4", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)-5.0f, (float)0.0f));
        PartDefinition ball11 = balls4.addOrReplaceChild("ball11", CubeListBuilder.create().texOffs(24, 22).mirror().addBox(-8.0f, -2.1f, -3.5f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).mirror(false).texOffs(24, 18).mirror().addBox(-8.0f, -2.1f, -3.5f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition ball12 = balls4.addOrReplaceChild("ball12", CubeListBuilder.create().texOffs(24, 22).addBox(-8.0f, -2.1f, 1.5f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.1f)).texOffs(24, 18).addBox(-8.0f, -2.1f, 1.5f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64, (int)64);
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

