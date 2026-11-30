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

public class Modelghostface_mask<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("manors_bounty", "modelghostface_mask"), "main");
    public final ModelPart head;
    public final ModelPart Head3;
    public final ModelPart bone3;
    public final ModelPart bone4;
    public final ModelPart bone5;
    public final ModelPart bone7;
    public final ModelPart body;
    public final ModelPart body2;
    public final ModelPart right_arm;
    public final ModelPart right_sleve;
    public final ModelPart left_arm;
    public final ModelPart left_sleve;
    public final ModelPart right_leg;
    public final ModelPart left_leg;

    public Modelghostface_mask(ModelPart root) {
        this.head = root.getChild("head");
        this.Head3 = this.head.getChild("Head3");
        this.bone3 = this.Head3.getChild("bone3");
        this.bone4 = this.Head3.getChild("bone4");
        this.bone5 = this.Head3.getChild("bone5");
        this.bone7 = this.head.getChild("bone7");
        this.body = root.getChild("body");
        this.body2 = this.body.getChild("body2");
        this.right_arm = root.getChild("right_arm");
        this.right_sleve = this.right_arm.getChild("right_sleve");
        this.left_arm = root.getChild("left_arm");
        this.left_sleve = this.left_arm.getChild("left_sleve");
        this.right_leg = root.getChild("right_leg");
        this.left_leg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5f, -8.5f, -4.5f, 9.0f, 9.0f, 9.0f, new CubeDeformation(0.1f)).texOffs(0, 81).addBox(-4.5f, -8.5f, -4.5f, 9.0f, 9.0f, 9.0f, new CubeDeformation(0.35f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 18).addBox(-7.0f, -2.0f, -1.0f, 8.0f, 11.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-6.0f, (float)-8.0f, (float)1.5f, (float)1.6791f, (float)-1.2812f, (float)-1.6142f));
        PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 18).mirror().addBox(-1.0f, -2.0f, -1.0f, 8.0f, 11.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)6.0f, (float)-8.0f, (float)1.5f, (float)1.6791f, (float)1.2812f, (float)1.6142f));
        PartDefinition cube_r3 = head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 18).addBox(-7.0f, 0.0f, -1.0f, 8.0f, 11.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.75f, (float)-9.25f, (float)6.5f, (float)0.1765f, (float)-0.4306f, (float)0.0086f));
        PartDefinition cube_r4 = head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 18).mirror().addBox(-1.0f, 0.0f, -1.0f, 8.0f, 11.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-0.75f, (float)-9.25f, (float)6.5f, (float)0.1765f, (float)0.4306f, (float)-0.0086f));
        PartDefinition Head3 = head.addOrReplaceChild("Head3", CubeListBuilder.create().texOffs(64, 0).addBox(-3.0f, -7.75f, -4.5f, 6.0f, 8.0f, 1.0f, new CubeDeformation(0.25f)).texOffs(78, 0).addBox(-1.0f, -2.75f, -4.255f, 2.0f, 7.0f, 1.0f, new CubeDeformation(0.5f)), PartPose.offset((float)0.0f, (float)0.25f, (float)-0.5f));
        PartDefinition bone3 = Head3.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(64, 16).addBox(-1.25f, -2.0f, -0.91f, 2.0f, 2.0f, 0.0f, new CubeDeformation(0.25f)).texOffs(66, 9).addBox(-1.6f, -2.5f, -0.92f, 1.0f, 2.0f, 0.0f, new CubeDeformation(0.2501f)).texOffs(63, 15).addBox(-1.75f, -1.0f, -0.91f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.249f)).texOffs(66, 11).addBox(-2.2f, -1.25f, -1.25f, 1.0f, 3.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-1.6f, (float)-4.25f, (float)-3.6f));
        PartDefinition bone4 = Head3.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(64, 16).mirror().addBox(-0.65f, -2.0f, -0.91f, 2.0f, 2.0f, 0.0f, new CubeDeformation(0.25f)).mirror(false).texOffs(66, 9).mirror().addBox(0.7f, -2.5f, -0.92f, 1.0f, 2.0f, 0.0f, new CubeDeformation(0.2501f)).mirror(false).texOffs(66, 11).mirror().addBox(1.3f, -1.25f, -1.25f, 1.0f, 3.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(63, 15).mirror().addBox(-0.15f, -1.0f, -0.91f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.249f)).mirror(false), PartPose.offset((float)1.5f, (float)-4.25f, (float)-3.6f));
        PartDefinition bone5 = Head3.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(65, 14).mirror().addBox(-1.0f, -1.4f, -1.32f, 2.0f, 1.0f, 1.0f, new CubeDeformation(-0.2f)).mirror(false).texOffs(68, 9).mirror().addBox(-1.0f, 0.0f, -0.92f, 2.0f, 6.0f, 0.0f, new CubeDeformation(0.15f)).mirror(false), PartPose.offset((float)0.0f, (float)-1.75f, (float)-3.7f));
        PartDefinition bone7 = head.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offset((float)-5.0f, (float)-10.05f, (float)4.75f));
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition body_r1 = body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(0, 18).mirror().addBox(-1.0f, -2.0f, -1.0f, 8.0f, 17.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)7.5f, (float)1.0f, (float)3.5f, (float)0.0361f, (float)0.8716f, (float)-0.2134f));
        PartDefinition body_r2 = body.addOrReplaceChild("body_r2", CubeListBuilder.create().texOffs(0, 18).mirror().addBox(-1.0f, -2.0f, -1.0f, 8.0f, 17.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)5.0f, (float)1.0f, (float)3.5f, (float)0.1887f, (float)0.1656f, (float)0.1604f));
        PartDefinition body_r3 = body.addOrReplaceChild("body_r3", CubeListBuilder.create().texOffs(0, 18).mirror().addBox(-1.0f, -2.0f, 1.0f, 8.0f, 17.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)7.5f, (float)1.0f, (float)-3.5f, (float)-0.0361f, (float)-0.8716f, (float)-0.2134f));
        PartDefinition body_r4 = body.addOrReplaceChild("body_r4", CubeListBuilder.create().texOffs(0, 18).addBox(-7.0f, -2.0f, -1.0f, 8.0f, 17.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-7.5f, (float)1.0f, (float)3.5f, (float)0.0361f, (float)-0.8716f, (float)0.2134f));
        PartDefinition body_r5 = body.addOrReplaceChild("body_r5", CubeListBuilder.create().texOffs(0, 18).addBox(-7.0f, -2.0f, -1.0f, 8.0f, 17.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-5.0f, (float)1.0f, (float)3.5f, (float)0.1887f, (float)-0.1656f, (float)-0.1604f));
        PartDefinition body_r6 = body.addOrReplaceChild("body_r6", CubeListBuilder.create().texOffs(0, 18).addBox(-7.0f, -2.0f, 1.0f, 8.0f, 17.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-7.5f, (float)1.0f, (float)-3.5f, (float)-0.0361f, (float)0.8716f, (float)0.2134f));
        PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(0, 51).addBox(-4.0f, -24.35f, -2.0f, 8.0f, 12.0f, 4.0f, new CubeDeformation(0.35f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition cube_r5 = body2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 18).addBox(-7.0f, -2.0f, 1.0f, 8.0f, 17.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.5f, (float)-17.5f, (float)5.5f, (float)2.9785f, (float)-0.2637f, (float)-3.0722f));
        PartDefinition cube_r6 = body2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 18).mirror().addBox(-1.0f, -2.0f, 1.0f, 8.0f, 17.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-0.5f, (float)-17.5f, (float)5.5f, (float)2.9785f, (float)0.2637f, (float)3.0722f));
        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset((float)-5.0f, (float)2.0f, (float)0.0f));
        PartDefinition right_sleve = right_arm.addOrReplaceChild("right_sleve", CubeListBuilder.create().texOffs(0, 35).addBox(-13.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.5f)), PartPose.offset((float)10.0f, (float)0.0f, (float)0.0f));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset((float)5.0f, (float)2.0f, (float)0.0f));
        PartDefinition left_sleve = left_arm.addOrReplaceChild("left_sleve", CubeListBuilder.create().texOffs(0, 35).mirror().addBox(9.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.5f)).mirror(false), PartPose.offset((float)-10.0f, (float)0.0f, (float)0.0f));
        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 67).addBox(-2.1f, 0.35f, -2.0f, 4.0f, 10.0f, 4.0f, new CubeDeformation(0.351f)), PartPose.offset((float)-1.9f, (float)12.0f, (float)0.0f));
        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(16, 67).mirror().addBox(-1.9f, 0.35f, -2.0f, 4.0f, 10.0f, 4.0f, new CubeDeformation(0.35f)).mirror(false), PartPose.offset((float)1.9f, (float)12.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)128, (int)128);
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

