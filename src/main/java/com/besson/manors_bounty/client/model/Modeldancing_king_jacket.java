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

public class Modeldancing_king_jacket<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("manors_bounty", "modeldancing_king_jacket"), "main");
    public final ModelPart body;
    public final ModelPart body2;
    public final ModelPart right_arm;
    public final ModelPart right_sleve;
    public final ModelPart left_arm;
    public final ModelPart left_sleve;
    public final ModelPart right_leg;
    public final ModelPart left_leg;
    public final ModelPart right_foot;
    public final ModelPart left_foot;

    public Modeldancing_king_jacket(ModelPart root) {
        this.body = root.getChild("body");
        this.body2 = this.body.getChild("body2");
        this.right_arm = root.getChild("right_arm");
        this.right_sleve = this.right_arm.getChild("right_sleve");
        this.left_arm = root.getChild("left_arm");
        this.left_sleve = this.left_arm.getChild("left_sleve");
        this.right_leg = root.getChild("right_leg");
        this.left_leg = root.getChild("left_leg");
        this.right_foot = root.getChild("right_foot");
        this.left_foot = root.getChild("left_foot");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0f, -24.35f, -2.0f, 8.0f, 12.0f, 4.0f, new CubeDeformation(0.35f)).texOffs(1, 16).addBox(-5.5f, -24.6f, -2.5f, 11.0f, 13.0f, 5.0f, new CubeDeformation(0.1f)).texOffs(0, 57).addBox(-6.5f, -24.6f, -2.5f, 13.0f, 2.0f, 5.0f, new CubeDeformation(0.2f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition cube_r1 = body2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 46).mirror().addBox(-1.0f, -2.0f, -4.0f, 0.0f, 2.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.8f, (float)-24.0f, (float)-1.0f, (float)0.6046f, (float)-0.2715f, (float)-0.3349f));
        PartDefinition cube_r2 = body2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 46).addBox(1.0f, -2.0f, -4.0f, 0.0f, 2.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.8f, (float)-24.0f, (float)-1.0f, (float)0.6046f, (float)0.2715f, (float)0.3349f));
        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset((float)-5.0f, (float)2.0f, (float)0.0f));
        PartDefinition right_sleve = right_arm.addOrReplaceChild("right_sleve", CubeListBuilder.create().texOffs(0, 34).addBox(-13.0f, -2.0f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.25f)).texOffs(0, 34).addBox(-13.2f, -2.0f, -2.0f, 4.0f, 4.0f, 4.0f, new CubeDeformation(0.349f)).texOffs(0, 44).addBox(-13.5f, 4.0f, -2.5f, 5.0f, 2.0f, 5.0f, new CubeDeformation(-0.16f)), PartPose.offset((float)10.0f, (float)0.0f, (float)0.0f));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset((float)5.0f, (float)2.0f, (float)0.0f));
        PartDefinition left_sleve = left_arm.addOrReplaceChild("left_sleve", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(9.0f, -2.0f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.25f)).mirror(false).texOffs(0, 34).mirror().addBox(9.2f, -2.0f, -2.0f, 4.0f, 4.0f, 4.0f, new CubeDeformation(0.349f)).mirror(false).texOffs(0, 44).mirror().addBox(8.5f, 4.0f, -2.5f, 5.0f, 2.0f, 5.0f, new CubeDeformation(-0.16f)).mirror(false), PartPose.offset((float)-10.0f, (float)0.0f, (float)0.0f));
        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(33, 0).addBox(-2.2f, 0.25f, -2.0f, 4.0f, 9.0f, 4.0f, new CubeDeformation(0.261f)), PartPose.offset((float)-1.9f, (float)12.0f, (float)0.0f));
        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(33, 0).mirror().addBox(-1.8f, 0.25f, -2.0f, 4.0f, 9.0f, 4.0f, new CubeDeformation(0.26f)).mirror(false), PartPose.offset((float)1.9f, (float)12.0f, (float)0.0f));
        PartDefinition right_foot = partdefinition.addOrReplaceChild("right_foot", CubeListBuilder.create().texOffs(33, 13).addBox(-2.2f, 9.25f, -2.0f, 4.0f, 2.0f, 4.0f, new CubeDeformation(0.259f)), PartPose.offset((float)-1.9f, (float)12.0f, (float)0.0f));
        PartDefinition left_foot = partdefinition.addOrReplaceChild("left_foot", CubeListBuilder.create().texOffs(33, 13).mirror().addBox(-1.8f, 9.25f, -2.0f, 4.0f, 2.0f, 4.0f, new CubeDeformation(0.25f)).mirror(false), PartPose.offset((float)1.9f, (float)12.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64, (int)64);
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.right_foot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.left_foot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

