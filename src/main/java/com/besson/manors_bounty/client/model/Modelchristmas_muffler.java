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

public class Modelchristmas_muffler<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("manors_bounty", "modelchristmas_muffler"), "main");
    public final ModelPart Body;
    public final ModelPart muffler;
    public final ModelPart Left_arm;
    public final ModelPart Right_arm;

    public Modelchristmas_muffler(ModelPart root) {
        this.Body = root.getChild("Body");
        this.muffler = this.Body.getChild("muffler");
        this.Left_arm = root.getChild("Left_arm");
        this.Right_arm = root.getChild("Right_arm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition muffler = Body.addOrReplaceChild("muffler", CubeListBuilder.create().texOffs(0, 16).addBox(-3.5f, -0.5f, -6.0f, 7.0f, 4.0f, 12.0f, new CubeDeformation(0.02f)).texOffs(26, 0).addBox(1.8f, 1.5f, -5.1f, 4.0f, 6.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r1 = muffler.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0f, -3.0f, -2.0f, 7.0f, 4.0f, 12.0f, new CubeDeformation(0.01f)), PartPose.offsetAndRotation((float)6.075f, (float)1.5f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)-0.3927f));
        PartDefinition cube_r2 = muffler.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(0.0f, -3.0f, -2.0f, 7.0f, 4.0f, 12.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-6.075f, (float)1.5f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition Left_arm = partdefinition.addOrReplaceChild("Left_arm", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition Right_arm = partdefinition.addOrReplaceChild("Right_arm", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64, (int)64);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}

