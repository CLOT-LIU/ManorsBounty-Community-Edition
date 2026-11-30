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

public class Modelspring_trap<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("manors_bounty", "modelspring_trap"), "main");
    public final ModelPart spring_bonnie;
    public final ModelPart head;
    public final ModelPart bone;
    public final ModelPart eyes;
    public final ModelPart jaw;
    public final ModelPart right_ear;
    public final ModelPart left_ear;
    public final ModelPart body;
    public final ModelPart right_arm;
    public final ModelPart left_arm;
    public final ModelPart right_leg;
    public final ModelPart left_leg;

    public Modelspring_trap(ModelPart root) {
        this.spring_bonnie = root.getChild("spring_bonnie");
        this.head = this.spring_bonnie.getChild("head");
        this.bone = this.head.getChild("bone");
        this.eyes = this.head.getChild("eyes");
        this.jaw = this.head.getChild("jaw");
        this.right_ear = this.head.getChild("right_ear");
        this.left_ear = this.head.getChild("left_ear");
        this.body = this.spring_bonnie.getChild("body");
        this.right_arm = this.spring_bonnie.getChild("right_arm");
        this.left_arm = this.spring_bonnie.getChild("left_arm");
        this.right_leg = this.spring_bonnie.getChild("right_leg");
        this.left_leg = this.spring_bonnie.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition spring_bonnie = partdefinition.addOrReplaceChild("spring_bonnie", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)30.35f, (float)0.0f));
        PartDefinition head = spring_bonnie.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0f, -8.75f, -4.5f, 8.0f, 6.0f, 9.0f, new CubeDeformation(0.6f)).texOffs(0, 44).addBox(-4.0f, -3.0f, -4.75f, 8.0f, 1.0f, 1.0f, new CubeDeformation(0.01f)).texOffs(18, 44).addBox(-3.0f, -5.0f, -6.0f, 6.0f, 3.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(10, 49).addBox(-1.0f, -4.85f, -6.1f, 2.0f, 1.0f, 1.0f, new CubeDeformation(0.25f)).texOffs(10, 48).addBox(-3.0f, -3.0f, -5.0f, 6.0f, 1.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-29.75f, (float)0.0f));
        PartDefinition bone = head.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(32, 44).mirror().addBox(-3.5f, -35.0f, -4.5f, 3.0f, 1.0f, 1.0f, new CubeDeformation(0.11f)).mirror(false).texOffs(32, 44).addBox(1.0f, -35.0f, -4.5f, 3.0f, 1.0f, 1.0f, new CubeDeformation(0.11f)), PartPose.offset((float)-0.25f, (float)27.5f, (float)-0.5f));
        PartDefinition eyes = head.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(32, 46).addBox(-3.3f, -39.0f, -4.5f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.1f)).texOffs(32, 49).addBox(-4.3f, -40.0f, -4.4f, 8.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)).texOffs(32, 46).mirror().addBox(1.0f, -39.0f, -4.5f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.1f)).mirror(false), PartPose.offset((float)0.15f, (float)32.0f, (float)-0.3f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 16).addBox(-4.5f, 1.25f, -8.0f, 9.0f, 2.0f, 10.0f, new CubeDeformation(-0.22f)).texOffs(22, 48).addBox(-2.0f, 0.75f, -8.0f, 4.0f, 1.0f, 0.0f, new CubeDeformation(0.0f)).texOffs(0, 46).addBox(-3.5f, 1.0f, -7.75f, 7.0f, 1.0f, 1.0f, new CubeDeformation(0.01f)), PartPose.offset((float)0.0f, (float)-3.0f, (float)3.0f));
        PartDefinition right_ear = head.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(40, 42).addBox(-2.0f, -2.5f, -1.75f, 4.0f, 4.0f, 3.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-3.0f, (float)-11.0f, (float)0.25f));
        PartDefinition left_ear = head.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(40, 32).addBox(-2.0f, -5.5f, -1.5f, 4.0f, 7.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(0, 48).addBox(0.0f, -9.5f, -1.5f, 2.0f, 4.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(16, 49).addBox(-1.0f, -8.5f, 0.0f, 2.0f, 3.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offset((float)3.0f, (float)-11.0f, (float)0.0f));
        PartDefinition body = spring_bonnie.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 28).addBox(-4.0f, -0.3f, -2.0f, 8.0f, 12.0f, 4.0f, new CubeDeformation(0.6f)), PartPose.offset((float)0.0f, (float)-30.35f, (float)0.0f));
        PartDefinition right_arm = spring_bonnie.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(24, 28).mirror().addBox(-3.25f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.51f)).mirror(false), PartPose.offset((float)-5.0f, (float)-28.35f, (float)0.0f));
        PartDefinition left_arm = spring_bonnie.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(24, 28).addBox(-0.75f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.51f)), PartPose.offset((float)5.0f, (float)-28.35f, (float)0.0f));
        PartDefinition right_leg = spring_bonnie.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(40, 16).addBox(-2.5f, -0.4f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.502f)), PartPose.offset((float)-1.9f, (float)-18.35f, (float)0.0f));
        PartDefinition left_leg = spring_bonnie.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(34, 0).addBox(-1.5f, -0.4f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.501f)), PartPose.offset((float)1.9f, (float)-18.35f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64, (int)64);
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.spring_bonnie.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

