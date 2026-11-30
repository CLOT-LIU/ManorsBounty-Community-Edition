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

public class Modelpops<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("manors_bounty", "modelpops"), "main");
    public final ModelPart Head;

    public Modelpops(ModelPart root) {
        this.Head = root.getChild("Head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0f, -9.25f, -4.0f, 8.0f, 10.0f, 8.0f, new CubeDeformation(0.55f)).texOffs(32, 28).addBox(-4.0f, -8.5f, -4.0f, 8.0f, 8.0f, 8.0f, new CubeDeformation(0.54f)).texOffs(32, 0).addBox(-4.0f, -9.25f, -4.0f, 8.0f, 10.0f, 8.0f, new CubeDeformation(1.0f)).texOffs(2, 2).addBox(-0.5f, -2.25f, -4.15f, 1.0f, 1.0f, 0.0f, new CubeDeformation(-0.4f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r1 = Head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 21).mirror().addBox(1.0f, -2.0f, -2.0f, 0.0f, 2.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)3.75f, (float)-9.25f, (float)3.5f, (float)-0.9782f, (float)0.8455f, (float)-0.4234f));
        PartDefinition cube_r2 = Head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 21).addBox(-1.0f, -2.0f, -2.0f, 0.0f, 2.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-3.75f, (float)-9.25f, (float)3.5f, (float)-0.9782f, (float)-0.8455f, (float)0.4234f));
        PartDefinition cube_r3 = Head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 21).mirror().addBox(1.0f, -2.0f, -3.0f, 0.0f, 2.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)3.75f, (float)-9.25f, (float)0.0f, (float)0.9782f, (float)-0.8455f, (float)-0.4234f));
        PartDefinition cube_r4 = Head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 21).addBox(-1.0f, -2.0f, -3.0f, 0.0f, 2.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-3.75f, (float)-9.25f, (float)0.0f, (float)0.9782f, (float)0.8455f, (float)0.4234f));
        PartDefinition cube_r5 = Head.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 21).mirror().addBox(-1.0f, -1.0f, -2.0f, 3.0f, 2.0f, 2.0f, new CubeDeformation(0.7f)).mirror(false), PartPose.offsetAndRotation((float)5.5f, (float)-8.75f, (float)2.75f, (float)0.0f, (float)0.0f, (float)0.6109f));
        PartDefinition cube_r6 = Head.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 21).addBox(-2.0f, -1.0f, -2.0f, 3.0f, 2.0f, 2.0f, new CubeDeformation(0.7f)), PartPose.offsetAndRotation((float)-5.5f, (float)-8.75f, (float)2.75f, (float)0.0f, (float)0.0f, (float)-0.6109f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64, (int)64);
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

